package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
public final class n11 implements t01 {
    public final HandlerThread a;
    public final Handler b;
    public final q11 c;
    public final e11 d;
    public final NativeInstance e;
    public final m11 f;
    public final Object g = new Object();
    public boolean h;
    public final l11 i;

    public n11(int i, c2c c2cVar, int i2, NativeInstance nativeInstance, m11 m11Var) {
        this.e = nativeInstance;
        this.f = m11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new q11(i, c2cVar, i2, false, new f60(handler, (byte) 0), null);
        this.d = new e11(this, true);
        this.i = new l11(nativeInstance);
    }

    @Override
    public final void b(a11 a11Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = a11Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(a11Var.a, a11Var.c, i)) {
                d("segment " + a11Var.a + " was not queued");
            }
            ArrayList arrayList = a11Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                d11 d11Var = (d11) obj;
                if (!this.i.a(a11Var.a, d11Var)) {
                    this.e.deliverListenerVideo(a11Var.a, d11Var.d, d11Var.e);
                }
            }
        }
    }

    @Override
    public final void d(String str) {
        if (n21.a) {
            qe4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void e(k01 k01Var) {
        this.c.b(k01Var);
    }

    @Override
    public final void f() {
        boolean z;
        m11 m11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            m11Var.onRejoinRequested();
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
    public final qi i(x01 x01Var, w01 w01Var) {
        return this.c.a(x01Var, new n(x01Var, w01Var, (byte) 28));
    }

    @Override
    public final s01 j(Runnable runnable, long j) {
        e20 e20Var = new e20(this, runnable, (byte) 29);
        this.b.postDelayed(e20Var, Math.max(0L, j));
        return new n(this, e20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        l11 l11Var = this.i;
        l11Var.f = true;
        ArrayList arrayList = new ArrayList(l11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l11Var.e((String) obj);
        }
        l11Var.e.clear();
        this.b.post(new ct0(this, (byte) 12));
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void c(long j) {
    }
}
