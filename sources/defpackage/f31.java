package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class f31 implements l21 {
    public final HandlerThread a;
    public final Handler b;
    public final i31 c;
    public final w21 d;
    public final NativeInstance e;
    public final e31 f;
    public final Object g = new Object();
    public boolean h;
    public final d31 i;

    public f31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, e31 e31Var) {
        this.e = nativeInstance;
        this.f = e31Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new i31(i, inputGroupCall, i2, false, new b70(handler, (byte) 0), null);
        this.d = new w21(this, true);
        this.i = new d31(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (g41.a) {
            tk4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(s21 s21Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = s21Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(s21Var.a, s21Var.c, i)) {
                a("segment " + s21Var.a + " was not queued");
            }
            ArrayList arrayList = s21Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v21 v21Var = (v21) obj;
                if (!this.i.a(s21Var.a, v21Var)) {
                    this.e.deliverListenerVideo(s21Var.a, v21Var.d, v21Var.e);
                }
            }
        }
    }

    @Override
    public final void e(c21 c21Var) {
        this.c.b(c21Var);
    }

    @Override
    public final void f() {
        boolean z;
        e31 e31Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            e31Var.onRejoinRequested();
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
    public final ri i(p21 p21Var, o21 o21Var) {
        return this.c.a(p21Var, new n(p21Var, o21Var, (byte) 28));
    }

    @Override
    public final k21 j(Runnable runnable, long j) {
        a30 a30Var = new a30(this, runnable, (byte) 29);
        this.b.postDelayed(a30Var, Math.max(0L, j));
        return new n(this, a30Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        d31 d31Var = this.i;
        d31Var.f = true;
        ArrayList arrayList = new ArrayList(d31Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d31Var.e((String) obj);
        }
        d31Var.e.clear();
        this.b.post(new qu0(this, (byte) 12));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
