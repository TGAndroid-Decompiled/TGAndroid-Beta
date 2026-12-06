package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class k11 implements q01 {
    public final HandlerThread a;
    public final Handler b;
    public final m11 c;
    public final b11 d;
    public final NativeInstance e;
    public final j11 f;
    public final Object g = new Object();
    public boolean h;
    public final i11 i;

    public k11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, j11 j11Var) {
        this.e = nativeInstance;
        this.f = j11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new m11(i, inputGroupCall, i2, false, new k50(handler, (byte) 0), null);
        this.d = new b11(this, true);
        this.i = new i11(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (j21.a) {
            if4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(x01 x01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = x01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(x01Var.a, x01Var.c, i)) {
                a("segment " + x01Var.a + " was not queued");
            }
            ArrayList arrayList = x01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a11 a11Var = (a11) obj;
                if (!this.i.a(x01Var.a, a11Var)) {
                    this.e.deliverListenerVideo(x01Var.a, a11Var.d, a11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(h01 h01Var) {
        this.c.b(h01Var);
    }

    @Override
    public final void f() {
        boolean z;
        j11 j11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            j11Var.onRejoinRequested();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.e.playListenerAudio(j, j2 * 1000, i);
            this.i.d(j, i, j2);
        }
    }

    @Override
    public final long h() {
        return System.nanoTime() / 1000000;
    }

    @Override
    public final kh i(u01 u01Var, t01 t01Var) {
        return this.c.a(u01Var, new o(u01Var, t01Var, (byte) 28));
    }

    @Override
    public final p01 j(Runnable runnable, long j) {
        c40 c40Var = new c40(this, runnable, (byte) 26);
        this.b.postDelayed(c40Var, Math.max(0L, j));
        return new o(this, c40Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        i11 i11Var = this.i;
        i11Var.f = true;
        ArrayList arrayList = new ArrayList(i11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i11Var.e((String) obj);
        }
        i11Var.e.clear();
        this.b.post(new ys0(this, (byte) 10));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
