package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class p11 implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final g11 d;
    public final NativeInstance e;
    public final o11 f;
    public final Object g = new Object();
    public boolean h;
    public final n11 i;

    public p11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, o11 o11Var) {
        this.e = nativeInstance;
        this.f = o11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new r11(i, inputGroupCall, i2, false, new q50(handler, (byte) 0), null);
        this.d = new g11(this, true);
        this.i = new n11(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            cg4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = c11Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(c11Var.a, c11Var.c, i)) {
                a("segment " + c11Var.a + " was not queued");
            }
            ArrayList arrayList = c11Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f11 f11Var = (f11) obj;
                if (!this.i.a(c11Var.a, f11Var)) {
                    this.e.deliverListenerVideo(c11Var.a, f11Var.d, f11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(m01 m01Var) {
        this.c.b(m01Var);
    }

    @Override
    public final void f() {
        boolean z;
        o11 o11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            o11Var.onRejoinRequested();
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
    public final qh i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, new o(z01Var, y01Var, (byte) 28));
    }

    @Override
    public final u01 j(Runnable runnable, long j) {
        d40 d40Var = new d40(this, runnable, (byte) 27);
        this.b.postDelayed(d40Var, Math.max(0L, j));
        return new o(this, d40Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        n11 n11Var = this.i;
        n11Var.f = true;
        ArrayList arrayList = new ArrayList(n11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n11Var.e((String) obj);
        }
        n11Var.e.clear();
        this.b.post(new ct0(this, (byte) 11));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
