package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class m11 implements s01 {
    public final HandlerThread a;
    public final Handler b;
    public final o11 c;
    public final d11 d;
    public final NativeInstance e;
    public final l11 f;
    public final Object g = new Object();
    public boolean h;
    public final k11 i;

    public m11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, l11 l11Var) {
        this.e = nativeInstance;
        this.f = l11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new o11(i, inputGroupCall, i2, false, new q50(handler, (byte) 0), null);
        this.d = new d11(this, true);
        this.i = new k11(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (l21.a) {
            zf4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(z01 z01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = z01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(z01Var.a, z01Var.c, i)) {
                a("segment " + z01Var.a + " was not queued");
            }
            ArrayList arrayList = z01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                c11 c11Var = (c11) obj;
                if (!this.i.a(z01Var.a, c11Var)) {
                    this.e.deliverListenerVideo(z01Var.a, c11Var.d, c11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(j01 j01Var) {
        this.c.b(j01Var);
    }

    @Override
    public final void f() {
        boolean z;
        l11 l11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            l11Var.onRejoinRequested();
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
    public final qh i(w01 w01Var, v01 v01Var) {
        return this.c.a(w01Var, new o(w01Var, v01Var, (byte) 28));
    }

    @Override
    public final r01 j(Runnable runnable, long j) {
        d40 d40Var = new d40(this, runnable, (byte) 27);
        this.b.postDelayed(d40Var, Math.max(0L, j));
        return new o(this, d40Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        k11 k11Var = this.i;
        k11Var.f = true;
        ArrayList arrayList = new ArrayList(k11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k11Var.e((String) obj);
        }
        k11Var.e.clear();
        this.b.post(new ys0(this, (byte) 11));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
