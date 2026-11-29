package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class g11 implements m01 {
    public final HandlerThread a;
    public final Handler b;
    public final i11 c;
    public final x01 d;
    public final NativeInstance e;
    public final f11 f;
    public final Object g = new Object();
    public boolean h;
    public final e11 i;

    public g11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, f11 f11Var) {
        this.e = nativeInstance;
        this.f = f11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new i11(i, inputGroupCall, i2, false, new h50(handler, (byte) 0), null);
        this.d = new x01(this, true);
        this.i = new e11(nativeInstance);
    }

    @Override
    public final void b(t01 t01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = t01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(t01Var.a, t01Var.c, i)) {
                c("segment " + t01Var.a + " was not queued");
            }
            ArrayList arrayList = t01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                w01 w01Var = (w01) obj;
                if (!this.i.a(t01Var.a, w01Var)) {
                    this.e.deliverListenerVideo(t01Var.a, w01Var.d, w01Var.e);
                }
            }
        }
    }

    @Override
    public final void c(String str) {
        if (f21.a) {
            fd4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void e(d01 d01Var) {
        this.c.b(d01Var);
    }

    @Override
    public final void f() {
        boolean z;
        f11 f11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            f11Var.onRejoinRequested();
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
    public final wh i(q01 q01Var, p01 p01Var) {
        return this.c.a(q01Var, new o(q01Var, p01Var, (byte) 28));
    }

    @Override
    public final l01 j(Runnable runnable, long j) {
        x30 x30Var = new x30(this, runnable, (byte) 27);
        this.b.postDelayed(x30Var, Math.max(0L, j));
        return new o(this, x30Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        e11 e11Var = this.i;
        e11Var.f = true;
        ArrayList arrayList = new ArrayList(e11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e11Var.e((String) obj);
        }
        e11Var.e.clear();
        this.b.post(new vs0(this, (byte) 10));
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
