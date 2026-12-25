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
public final class rw7 implements c0d {
    public final Context a;
    public final rq2 b;
    public final at4 c;
    public final b0d d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final wj3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public ntf m;
    public yj3 n;
    public pj3 o;
    public e5b p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public rw7(Context context, wj3 wj3Var, rq2 rq2Var, b0d b0dVar, Executor executor, boolean z) {
        tjf.f(k09.B(wj3Var));
        this.a = context;
        this.b = rq2Var;
        this.d = b0dVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = swc.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new iw2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        at4 at4Var = new at4((byte) 14);
        this.c = at4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = wj3Var.b();
        b.b = at4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = e5b.c;
        zv4 zv4Var = x06.b;
        this.l = zp9.e;
        this.m = ntf.e;
    }

    public final szc a(int i) {
        boolean z;
        String str = swc.a;
        SparseArray sparseArray = this.f;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        return (szc) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        gbc gbcVar = (gbc) this.i.peek();
        if (gbcVar != null) {
            yj3 yj3Var = this.n;
            yj3Var.getClass();
            s95 s95Var = gbcVar.a;
            int i = s95Var.c;
            int i2 = s95Var.d;
            e5b e5bVar = this.p;
            if (i != e5bVar.a || i2 != e5bVar.b) {
                fx4 fx4Var = new fx4();
                fx4Var.K = this.b;
                fx4Var.z = i;
                fx4Var.A = i2;
                yj3Var.h(3, 0L, new gx4(fx4Var), this.l);
                this.p = new e5b(i, i2);
            }
            int i3 = gbcVar.a.a;
            long j = gbcVar.b;
            tjf.q(!yj3Var.x);
            lw2 lw2Var = yj3Var.m;
            synchronized (lw2Var) {
                z = lw2Var.b;
            }
            if (z && !yj3Var.y) {
                qv2 qv2Var = (qv2) yj3Var.f.j;
                qv2Var.getClass();
                qv2Var.j(i3, j);
                this.i.remove();
                if (this.q && this.i.isEmpty()) {
                    yj3Var.k();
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
        tjf.q(z);
        yj3 c = this.h.c(this.a, this.b, this.k, gv3.a, new jo4(this, (byte) 21));
        this.n = c;
        ow7 ow7Var = new ow7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        if (sparseArray.indexOfKey(3) >= 0) {
            z2 = true;
        }
        tjf.q(z2);
        ((v26) sparseArray.get(3)).a.p(ow7Var);
        pj3 pj3Var = new pj3(this.a, this.c, this.g, new mo4(this, (byte) 20), new ow7(this));
        this.o = pj3Var;
        pj3Var.k = this.m;
    }

    @Override
    public final boolean f(int i) {
        return ((yj3) a(i)).g();
    }

    @Override
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i < sparseArray.size()) {
                ((yj3) ((szc) sparseArray.get(sparseArray.keyAt(i)))).e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int g(int i) {
        qv2 qv2Var = (qv2) ((yj3) a(i)).f.j;
        if (qv2Var != null) {
            return qv2Var.g();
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
        String str = swc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(!z);
        pj3 pj3Var = this.o;
        pj3Var.getClass();
        synchronized (pj3Var) {
            tjf.q(!swc.l(pj3Var.f, i));
            pj3Var.f.put(i, new oj3());
            if (pj3Var.o == -1) {
                pj3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new ri(this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new re(this, i, (byte) 9)));
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        SparseArray sparseArray = (SparseArray) ((yj3) a(i)).f.h;
        String str = swc.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        return ((v26) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        yj3 yj3Var = this.n;
        yj3Var.getClass();
        tjf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !yj3Var.j);
        yj3Var.g.g(new kj3(yj3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, gx4 gx4Var, List list, long j) {
        ((yj3) a(i)).h(i2, j, gx4Var, list);
    }

    @Override
    public final void m(ntf ntfVar) {
        this.m = ntfVar;
        pj3 pj3Var = this.o;
        if (pj3Var != null) {
            pj3Var.k = ntfVar;
        }
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, hy2 hy2Var) {
        return ((yj3) a(i)).f(bitmap, hy2Var);
    }

    @Override
    public final boolean o() {
        return this.t;
    }

    @Override
    public final void p(yyb yybVar) {
        yj3 yj3Var = this.n;
        yj3Var.getClass();
        yj3Var.j(yybVar);
    }

    @Override
    public final void q(int i) {
        ((yj3) a(i)).k();
    }

    @Override
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((yj3) ((szc) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        pj3 pj3Var = this.o;
        if (pj3Var != null) {
            synchronized (pj3Var) {
                try {
                    pj3Var.e.e(new lj3(pj3Var, (byte) 0));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        yj3 yj3Var = this.n;
        if (yj3Var != null) {
            yj3Var.i();
            this.n = null;
        }
        this.g.submit(new r17(this, (byte) 16));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            b2e.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
