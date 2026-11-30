package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class h01 implements nz0 {
    public final HandlerThread a;
    public final Handler b;
    public final j01 c;
    public final yz0 d;
    public final NativeInstance e;
    public final g01 f;
    public final Object g = new Object();
    public boolean h;
    public final f01 i;

    public h01(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, g01 g01Var) {
        this.e = nativeInstance;
        this.f = g01Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new j01(i, inputGroupCall, i2, false, new h40(handler, (byte) 0), null);
        this.d = new yz0(this, true);
        this.i = new f01(nativeInstance);
    }

    @Override
    public final void b(uz0 uz0Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = uz0Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(uz0Var.a, uz0Var.c, i)) {
                c("segment " + uz0Var.a + " was not queued");
            }
            ArrayList arrayList = uz0Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                xz0 xz0Var = (xz0) obj;
                if (!this.i.a(uz0Var.a, xz0Var)) {
                    this.e.deliverListenerVideo(uz0Var.a, xz0Var.d, xz0Var.e);
                }
            }
        }
    }

    @Override
    public final void c(String str) {
        if (g11.a) {
            yc4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void e(ez0 ez0Var) {
        this.c.b(ez0Var);
    }

    @Override
    public final void f() {
        boolean z;
        g01 g01Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            g01Var.onRejoinRequested();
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
    public final vg i(rz0 rz0Var, qz0 qz0Var) {
        return this.c.a(rz0Var, new o(rz0Var, qz0Var, (byte) 28));
    }

    @Override
    public final mz0 j(Runnable runnable, long j) {
        z20 z20Var = new z20(this, runnable, (byte) 26);
        this.b.postDelayed(z20Var, Math.max(0L, j));
        return new o(this, z20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        f01 f01Var = this.i;
        f01Var.f = true;
        ArrayList arrayList = new ArrayList(f01Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f01Var.e((String) obj);
        }
        f01Var.e.clear();
        this.b.post(new fv0(this, (byte) 8));
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
