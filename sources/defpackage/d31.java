package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class d31 implements j21 {
    public final HandlerThread a;
    public final Handler b;
    public final g31 c;
    public final u21 d;
    public final NativeInstance e;
    public final c31 f;
    public final Object g = new Object();
    public boolean h;
    public final b31 i;

    public d31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, c31 c31Var) {
        this.e = nativeInstance;
        this.f = c31Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new g31(i, inputGroupCall, i2, false, new b70(handler, (byte) 0), null);
        this.d = new u21(this, true);
        this.i = new b31(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (e41.a) {
            rk4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(q21 q21Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = q21Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(q21Var.a, q21Var.c, i)) {
                a("segment " + q21Var.a + " was not queued");
            }
            ArrayList arrayList = q21Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t21 t21Var = (t21) obj;
                if (!this.i.a(q21Var.a, t21Var)) {
                    this.e.deliverListenerVideo(q21Var.a, t21Var.d, t21Var.e);
                }
            }
        }
    }

    @Override
    public final void e(a21 a21Var) {
        this.c.b(a21Var);
    }

    @Override
    public final void f() {
        boolean z;
        c31 c31Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            c31Var.onRejoinRequested();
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
    public final ri i(n21 n21Var, m21 m21Var) {
        return this.c.a(n21Var, new n(n21Var, m21Var, (byte) 28));
    }

    @Override
    public final i21 j(Runnable runnable, long j) {
        a30 a30Var = new a30(this, runnable, (byte) 29);
        this.b.postDelayed(a30Var, Math.max(0L, j));
        return new n(this, a30Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        b31 b31Var = this.i;
        b31Var.f = true;
        ArrayList arrayList = new ArrayList(b31Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b31Var.e((String) obj);
        }
        b31Var.e.clear();
        this.b.post(new pu0(this, (byte) 12));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
