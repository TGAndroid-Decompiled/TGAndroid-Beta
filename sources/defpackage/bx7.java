package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class bx7 implements tke {
    public final Context a;
    public final lq2 b;
    public final us4 c;
    public final ske d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final pj3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public ceh m;
    public rj3 n;
    public ij3 o;
    public w5b p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public bx7(Context context, pj3 pj3Var, lq2 lq2Var, ske skeVar, Executor executor, boolean z) {
        i4h.f(g19.B(pj3Var));
        this.a = context;
        this.b = lq2Var;
        this.d = skeVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = ghe.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new cw2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        us4 us4Var = new us4((byte) 14);
        this.c = us4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = pj3Var.b();
        b.b = us4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = w5b.c;
        vv4 vv4Var = t06.b;
        this.l = tq9.e;
        this.m = ceh.e;
    }

    public final jke a(int i) {
        boolean z;
        String str = ghe.a;
        SparseArray sparseArray = this.f;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        return (jke) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        vvd vvdVar = (vvd) this.i.peek();
        if (vvdVar != null) {
            rj3 rj3Var = this.n;
            rj3Var.getClass();
            o95 o95Var = vvdVar.a;
            int i = o95Var.c;
            int i2 = o95Var.d;
            w5b w5bVar = this.p;
            if (i != w5bVar.a || i2 != w5bVar.b) {
                bx4 bx4Var = new bx4();
                bx4Var.K = this.b;
                bx4Var.z = i;
                bx4Var.A = i2;
                rj3Var.h(3, 0L, new cx4(bx4Var), this.l);
                this.p = new w5b(i, i2);
            }
            int i3 = vvdVar.a.a;
            long j = vvdVar.b;
            i4h.q(!rj3Var.x);
            fw2 fw2Var = rj3Var.m;
            synchronized (fw2Var) {
                z = fw2Var.b;
            }
            if (z && !rj3Var.y) {
                kv2 kv2Var = (kv2) rj3Var.f.j;
                kv2Var.getClass();
                kv2Var.j(i3, j);
                this.i.remove();
                if (this.q && this.i.isEmpty()) {
                    rj3Var.k();
                }
            }
        }
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e() {
        boolean z;
        boolean z2 = false;
        if (this.f.size() == 0 && this.o == null && this.n == null && !this.r) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        rj3 c = this.h.c(this.a, this.b, this.k, cv3.a, new kc5(this, (byte) 12));
        this.n = c;
        yw7 yw7Var = new yw7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        if (sparseArray.indexOfKey(3) >= 0) {
            z2 = true;
        }
        i4h.q(z2);
        ((r26) sparseArray.get(3)).a.p(yw7Var);
        ij3 ij3Var = new ij3(this.a, this.c, this.g, new hk3(this, (byte) 26), new yw7(this));
        this.o = ij3Var;
        ij3Var.k = this.m;
    }

    @Override
    public final boolean f(int i) {
        return ((rj3) a(i)).g();
    }

    @Override
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i < sparseArray.size()) {
                ((rj3) ((jke) sparseArray.get(sparseArray.keyAt(i)))).e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int g(int i) {
        kv2 kv2Var = (kv2) ((rj3) a(i)).f.j;
        if (kv2Var != null) {
            return kv2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.l = list;
    }

    @Override
    public final void i(int i) {
        boolean z;
        SparseArray sparseArray = this.f;
        String str = ghe.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(!z);
        ij3 ij3Var = this.o;
        ij3Var.getClass();
        synchronized (ij3Var) {
            i4h.q(!ghe.l(ij3Var.f, i));
            ij3Var.f.put(i, new hj3());
            if (ij3Var.o == -1) {
                ij3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new qi(this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new re(this, i, (byte) 9)));
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        SparseArray sparseArray = (SparseArray) ((rj3) a(i)).f.h;
        String str = ghe.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        return ((r26) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        rj3 rj3Var = this.n;
        rj3Var.getClass();
        i4h.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !rj3Var.j);
        rj3Var.g.g(new dj3(rj3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, cx4 cx4Var, List list, long j) {
        ((rj3) a(i)).h(i2, j, cx4Var, list);
    }

    @Override
    public final void m(ceh cehVar) {
        this.m = cehVar;
        ij3 ij3Var = this.o;
        if (ij3Var != null) {
            ij3Var.k = cehVar;
        }
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, by2 by2Var) {
        return ((rj3) a(i)).f(bitmap, by2Var);
    }

    @Override
    public final boolean o() {
        return this.t;
    }

    @Override
    public final void p(yzb yzbVar) {
        rj3 rj3Var = this.n;
        rj3Var.getClass();
        rj3Var.j(yzbVar);
    }

    @Override
    public final void q(int i) {
        ((rj3) a(i)).k();
    }

    @Override
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((rj3) ((jke) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        ij3 ij3Var = this.o;
        if (ij3Var != null) {
            synchronized (ij3Var) {
                try {
                    ij3Var.e.e(new ej3(ij3Var, (byte) 0));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        rj3 rj3Var = this.n;
        if (rj3Var != null) {
            rj3Var.i();
            this.n = null;
        }
        this.g.submit(new c57(this, (byte) 14));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            rmf.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
