package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class r5b implements o1d {
    public final Context a;
    public final c1d b;
    public final tq2 c;
    public final n1d d;
    public final Executor e;
    public final boolean f;
    public e1d g;
    public f0c h;
    public b16 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public r5b(Context context, c1d c1dVar, tq2 tq2Var, n1d n1dVar, Executor executor, boolean z) {
        this.a = context;
        this.b = c1dVar;
        this.c = tq2Var;
        this.d = n1dVar;
        this.e = executor;
        bw4 bw4Var = b16.b;
        this.i = zq9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void d() {
        e1d e1dVar = this.g;
        e1dVar.getClass();
        ak3 ak3Var = (ak3) e1dVar;
        qs9 qs9Var = ak3Var.v;
        if (qs9Var != null) {
            if (qs9Var.j == 0) {
                return;
            }
            ak3Var.g.f(new tj3(ak3Var, (byte) 0), true);
            return;
        }
        yid.d("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final boolean f(int i) {
        this.g.getClass();
        return ((ak3) this.g).g();
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((ak3) this.g).e();
    }

    @Override
    public final int g(int i) {
        this.g.getClass();
        sv2 sv2Var = (sv2) ((ak3) this.g).f.j;
        if (sv2Var != null) {
            return sv2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.i = b16.q(list);
    }

    @Override
    public final void i(int i) {
        boolean z;
        boolean z2 = false;
        if (this.g == null && !this.j) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        alf.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        e1d a = this.b.a(this.a, this.c, this.f, new pl2(this));
        this.g = a;
        f0c f0cVar = this.h;
        if (f0cVar != null) {
            ((ak3) a).j(f0cVar);
        }
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((ak3) this.g).f.h;
        String str = ayc.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        return ((z26) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        this.g.getClass();
        ak3 ak3Var = (ak3) this.g;
        alf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !ak3Var.j);
        ak3Var.g.g(new mj3(ak3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, ix4 ix4Var, List list, long j) {
        this.g.getClass();
        e1d e1dVar = this.g;
        ?? u06Var = new u06(4);
        u06Var.d(list);
        u06Var.d(this.i);
        ((ak3) e1dVar).h(i2, j, ix4Var, u06Var.g());
    }

    @Override
    public final void m(wuf wufVar) {
        alf.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", wufVar.equals(wuf.e));
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, jy2 jy2Var) {
        this.g.getClass();
        return ((ak3) this.g).f(bitmap, jy2Var);
    }

    @Override
    public final boolean o() {
        return this.k;
    }

    @Override
    public final void p(f0c f0cVar) {
        this.h = f0cVar;
        e1d e1dVar = this.g;
        if (e1dVar != null) {
            ((ak3) e1dVar).j(f0cVar);
        }
    }

    @Override
    public final void q(int i) {
        this.g.getClass();
        ((ak3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        e1d e1dVar = this.g;
        if (e1dVar != null) {
            ((ak3) e1dVar).i();
        }
        this.j = true;
    }

    @Override
    public final void e() {
    }
}
