package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class f21 implements l11 {
    public final HandlerThread a;
    public final Handler b;
    public final h21 c;
    public final w11 d;
    public final NativeInstance e;
    public final e21 f;
    public final Object g = new Object();
    public boolean h;
    public final d21 i;

    public f21(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, e21 e21Var) {
        this.e = nativeInstance;
        this.f = e21Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new h21(i, inputGroupCall, i2, false, new b60(handler, (byte) 0), null);
        this.d = new w11(this, true);
        this.i = new d21(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (g31.a) {
            pj4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(s11 s11Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = s11Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(s11Var.a, s11Var.c, i)) {
                a("segment " + s11Var.a + " was not queued");
            }
            ArrayList arrayList = s11Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v11 v11Var = (v11) obj;
                if (!this.i.a(s11Var.a, v11Var)) {
                    this.e.deliverListenerVideo(s11Var.a, v11Var.d, v11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(c11 c11Var) {
        this.c.b(c11Var);
    }

    @Override
    public final void f() {
        boolean z;
        e21 e21Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            e21Var.onRejoinRequested();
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
    public final rh i(p11 p11Var, o11 o11Var) {
        return this.c.a(p11Var, new n(p11Var, o11Var, (byte) 28));
    }

    @Override
    public final k11 j(Runnable runnable, long j) {
        n40 n40Var = new n40(this, runnable, (byte) 28);
        this.b.postDelayed(n40Var, Math.max(0L, j));
        return new n(this, n40Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        d21 d21Var = this.i;
        d21Var.f = true;
        ArrayList arrayList = new ArrayList(d21Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d21Var.e((String) obj);
        }
        d21Var.e.clear();
        this.b.post(new rt0(this, (byte) 10));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
