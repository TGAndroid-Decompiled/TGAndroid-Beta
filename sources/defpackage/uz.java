package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
public final class uz implements e07 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public c1 c;
    public final AtomicReference d;
    public final fw2 e;
    public boolean f;

    public uz(MediaCodec mediaCodec, HandlerThread handlerThread) {
        fw2 fw2Var = new fw2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = fw2Var;
        this.d = new AtomicReference();
    }

    public static tz a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new tz();
            }
            return (tz) arrayDeque.removeFirst();
        }
    }

    public static void b(tz tzVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(tzVar);
        }
    }

    @Override
    public final void c(int i, z83 z83Var, long j, int i2) {
        e1();
        tz a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = z83Var.f;
        int[] iArr = z83Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 != null && iArr2.length >= iArr.length) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = z83Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 != null && iArr4.length >= iArr3.length) {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            } else {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = z83Var.b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 != null && bArr2.length >= bArr.length) {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = z83Var.a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 != null && bArr4.length >= bArr3.length) {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            } else {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = z83Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(z83Var.g, z83Var.h));
        }
        c1 c1Var = this.c;
        String str = ghe.a;
        c1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override
    public final void e1() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException == null) {
            return;
        }
        throw runtimeException;
    }

    @Override
    public final void flush() {
        if (this.f) {
            try {
                c1 c1Var = this.c;
                c1Var.getClass();
                c1Var.removeCallbacksAndMessages(null);
                fw2 fw2Var = this.e;
                fw2Var.d();
                c1 c1Var2 = this.c;
                c1Var2.getClass();
                c1Var2.obtainMessage(3).sendToTarget();
                fw2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                oga.r(e);
            }
        }
    }

    @Override
    public final void h(int i, int i2, int i3, long j) {
        e1();
        tz a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        c1 c1Var = this.c;
        String str = ghe.a;
        c1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override
    public final void setParameters(Bundle bundle) {
        e1();
        c1 c1Var = this.c;
        String str = ghe.a;
        c1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override
    public final void start() {
        if (!this.f) {
            HandlerThread handlerThread = this.b;
            handlerThread.start();
            this.c = new c1(this, handlerThread.getLooper(), (byte) 1);
            this.f = true;
        }
    }
}
