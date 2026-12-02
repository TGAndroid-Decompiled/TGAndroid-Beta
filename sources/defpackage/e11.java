package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class e11 implements k01 {
    public final HandlerThread a;
    public final Handler b;
    public final g11 c;
    public final v01 d;
    public final NativeInstance e;
    public final d11 f;
    public final Object g = new Object();
    public boolean h;
    public final c11 i;

    public e11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, d11 d11Var) {
        this.e = nativeInstance;
        this.f = d11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new g11(i, inputGroupCall, i2, false, new e50(handler, (byte) 0), null);
        this.d = new v01(this, true);
        this.i = new c11(nativeInstance);
    }

    @Override
    public final void b(r01 r01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = r01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(r01Var.a, r01Var.c, i)) {
                c("segment " + r01Var.a + " was not queued");
            }
            ArrayList arrayList = r01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u01 u01Var = (u01) obj;
                if (!this.i.a(r01Var.a, u01Var)) {
                    this.e.deliverListenerVideo(r01Var.a, u01Var.d, u01Var.e);
                }
            }
        }
    }

    @Override
    public final void c(String str) {
        if (d21.a) {
            ve4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void e(b01 b01Var) {
        this.c.b(b01Var);
    }

    @Override
    public final void f() {
        boolean z;
        d11 d11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            d11Var.onRejoinRequested();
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
    public final dh i(o01 o01Var, n01 n01Var) {
        return this.c.a(o01Var, new o(o01Var, n01Var, (byte) 28));
    }

    @Override
    public final j01 j(Runnable runnable, long j) {
        w30 w30Var = new w30(this, runnable, (byte) 26);
        this.b.postDelayed(w30Var, Math.max(0L, j));
        return new o(this, w30Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        c11 c11Var = this.i;
        c11Var.f = true;
        ArrayList arrayList = new ArrayList(c11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c11Var.e((String) obj);
        }
        c11Var.e.clear();
        this.b.post(new ss0(this, (byte) 10));
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
