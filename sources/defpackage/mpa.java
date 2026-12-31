package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class mpa implements dnf {
    public final Context a;
    public final rmf b;
    public final jm2 c;
    public final cnf d;
    public final Executor e;
    public final boolean f;
    public tmf g;
    public xib h;
    public vr5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public mpa(Context context, rmf rmfVar, jm2 jm2Var, cnf cnfVar, Executor executor, boolean z) {
        this.a = context;
        this.b = rmfVar;
        this.c = jm2Var;
        this.d = cnfVar;
        this.e = executor;
        mp4 mp4Var = vr5.b;
        this.i = wd9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void e() {
        tmf tmfVar = this.g;
        tmfVar.getClass();
        gf3 gf3Var = (gf3) tmfVar;
        nf9 nf9Var = gf3Var.v;
        if (nf9Var != null) {
            if (nf9Var.j == 0) {
                return;
            }
            gf3Var.g.f(new ze3(gf3Var, (byte) 0), true);
            return;
        }
        w7g.c("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((gf3) this.g).e();
    }

    @Override
    public final boolean g(int i) {
        this.g.getClass();
        return ((gf3) this.g).g();
    }

    @Override
    public final int h(int i) {
        this.g.getClass();
        gr2 gr2Var = (gr2) ((gf3) this.g).f.j;
        if (gr2Var != null) {
            return gr2Var.g();
        }
        return 0;
    }

    @Override
    public final void i(List list) {
        this.i = vr5.q(list);
    }

    @Override
    public final void j(int i) {
        boolean z;
        boolean z2 = false;
        if (this.g == null && !this.j) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        a7i.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        tmf a = this.b.a(this.a, this.c, this.f, new hh2(this));
        this.g = a;
        xib xibVar = this.h;
        if (xibVar != null) {
            ((gf3) a).j(xibVar);
        }
    }

    @Override
    public final Surface k(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((gf3) this.g).f.h;
        String str = pjf.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return ((tt5) sparseArray.get(1)).a.f();
    }

    @Override
    public final void l(long j) {
        this.g.getClass();
        gf3 gf3Var = (gf3) this.g;
        a7i.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !gf3Var.j);
        gf3Var.g.g(new se3(gf3Var, j, (byte) 1));
    }

    @Override
    public final void m(int i, int i2, qq4 qq4Var, List list, long j) {
        this.g.getClass();
        tmf tmfVar = this.g;
        ?? pr5Var = new pr5(4);
        pr5Var.d(list);
        pr5Var.d(this.i);
        ((gf3) tmfVar).h(i2, j, qq4Var, pr5Var.g());
    }

    @Override
    public final void n(rfi rfiVar) {
        a7i.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", rfiVar.equals(rfi.d));
    }

    @Override
    public final boolean o(int i, Bitmap bitmap, vt2 vt2Var) {
        this.g.getClass();
        return ((gf3) this.g).f(bitmap, vt2Var);
    }

    @Override
    public final boolean p() {
        return this.k;
    }

    @Override
    public final void q(xib xibVar) {
        this.h = xibVar;
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((gf3) tmfVar).j(xibVar);
        }
    }

    @Override
    public final void r(int i) {
        this.g.getClass();
        ((gf3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((gf3) tmfVar).i();
        }
        this.j = true;
    }

    @Override
    public final void f() {
    }
}
