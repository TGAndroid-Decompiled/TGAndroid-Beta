package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
public final class ry implements dt6 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public d1 c;
    public final AtomicReference d;
    public final eu2 e;
    public boolean f;

    public ry(MediaCodec mediaCodec, HandlerThread handlerThread) {
        eu2 eu2Var = new eu2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = eu2Var;
        this.d = new AtomicReference();
    }

    public static qy a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new qy();
            }
            return (qy) arrayDeque.removeFirst();
        }
    }

    public static void b(qy qyVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(qyVar);
        }
    }

    @Override
    public final void W0() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException == null) {
            return;
        }
        throw runtimeException;
    }

    @Override
    public final void e(int i, b73 b73Var, long j, int i2) {
        W0();
        qy a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = b73Var.f;
        int[] iArr = b73Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 != null && iArr2.length >= iArr.length) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = b73Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 != null && iArr4.length >= iArr3.length) {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            } else {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = b73Var.b;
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
        byte[] bArr3 = b73Var.a;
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
        cryptoInfo.mode = b73Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(b73Var.g, b73Var.h));
        }
        d1 d1Var = this.c;
        String str = nmc.a;
        d1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override
    public final void flush() {
        if (this.f) {
            try {
                d1 d1Var = this.c;
                d1Var.getClass();
                d1Var.removeCallbacksAndMessages(null);
                eu2 eu2Var = this.e;
                synchronized (eu2Var) {
                    eu2Var.b = false;
                }
                d1 d1Var2 = this.c;
                d1Var2.getClass();
                d1Var2.obtainMessage(3).sendToTarget();
                eu2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                jja.l(e);
            }
        }
    }

    @Override
    public final void j(int i, int i2, int i3, long j) {
        W0();
        qy a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        d1 d1Var = this.c;
        String str = nmc.a;
        d1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override
    public final void setParameters(Bundle bundle) {
        W0();
        d1 d1Var = this.c;
        String str = nmc.a;
        d1Var.obtainMessage(4, bundle).sendToTarget();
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
            this.c = new d1(this, handlerThread.getLooper(), (byte) 1);
            this.f = true;
        }
    }
}
