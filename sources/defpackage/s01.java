package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class s01 implements yz0 {
    public final HandlerThread a;
    public final Handler b;
    public final u01 c;
    public final j01 d;
    public final NativeInstance e;
    public final r01 f;
    public final Object g = new Object();
    public boolean h;
    public final q01 i;

    public s01(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, r01 r01Var) {
        this.e = nativeInstance;
        this.f = r01Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new u01(i, inputGroupCall, i2, false, new r40(handler, (byte) 0), null);
        this.d = new j01(this, true);
        this.i = new q01(nativeInstance);
    }

    @Override
    public final void b(f01 f01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = f01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(f01Var.a, f01Var.c, i)) {
                c("segment " + f01Var.a + " was not queued");
            }
            ArrayList arrayList = f01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                i01 i01Var = (i01) obj;
                if (!this.i.a(f01Var.a, i01Var)) {
                    this.e.deliverListenerVideo(f01Var.a, i01Var.d, i01Var.e);
                }
            }
        }
    }

    @Override
    public final void c(String str) {
        if (r11.a) {
            zd4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void e(pz0 pz0Var) {
        this.c.b(pz0Var);
    }

    @Override
    public final void f() {
        boolean z;
        r01 r01Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            r01Var.onRejoinRequested();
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
    public final vg i(c01 c01Var, b01 b01Var) {
        return this.c.a(c01Var, new o(c01Var, b01Var, (byte) 28));
    }

    @Override
    public final xz0 j(Runnable runnable, long j) {
        j30 j30Var = new j30(this, runnable, (byte) 26);
        this.b.postDelayed(j30Var, Math.max(0L, j));
        return new o(this, j30Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        q01 q01Var = this.i;
        q01Var.f = true;
        ArrayList arrayList = new ArrayList(q01Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q01Var.e((String) obj);
        }
        q01Var.e.clear();
        this.b.post(new gs0(this, (byte) 10));
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
