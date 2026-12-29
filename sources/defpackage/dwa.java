package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class dwa implements aff {
    public final Context a;
    public final oef b;
    public final xn2 c;
    public final zef d;
    public final Executor e;
    public final boolean f;
    public qef g;
    public iqb h;
    public fv5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public dwa(Context context, oef oefVar, xn2 xn2Var, zef zefVar, Executor executor, boolean z) {
        this.a = context;
        this.b = oefVar;
        this.c = xn2Var;
        this.d = zefVar;
        this.e = executor;
        yr4 yr4Var = fv5.b;
        this.i = gj9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void d() {
        qef qefVar = this.g;
        qefVar.getClass();
        xg3 xg3Var = (xg3) qefVar;
        yk9 yk9Var = xg3Var.v;
        if (yk9Var != null) {
            if (yk9Var.j == 0) {
                return;
            }
            xg3Var.g.f(new qg3(xg3Var, (byte) 0), true);
            return;
        }
        xwf.c("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final boolean f(int i) {
        this.g.getClass();
        return ((xg3) this.g).g();
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((xg3) this.g).e();
    }

    @Override
    public final int g(int i) {
        this.g.getClass();
        ws2 ws2Var = (ws2) ((xg3) this.g).f.j;
        if (ws2Var != null) {
            return ws2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.i = fv5.q(list);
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
        wyh.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        wyh.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        qef a = this.b.a(this.a, this.c, this.f, new ui2(this));
        this.g = a;
        iqb iqbVar = this.h;
        if (iqbVar != null) {
            ((xg3) a).j(iqbVar);
        }
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((xg3) this.g).f.h;
        String str = lbf.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        return ((dx5) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        this.g.getClass();
        xg3 xg3Var = (xg3) this.g;
        wyh.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !xg3Var.j);
        xg3Var.g.g(new jg3(xg3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, et4 et4Var, List list, long j) {
        this.g.getClass();
        qef qefVar = this.g;
        ?? yu5Var = new yu5(4);
        yu5Var.d(list);
        yu5Var.d(this.i);
        ((xg3) qefVar).h(i2, j, et4Var, yu5Var.g());
    }

    @Override
    public final void m(d8i d8iVar) {
        wyh.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", d8iVar.equals(d8i.e));
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, kv2 kv2Var) {
        this.g.getClass();
        return ((xg3) this.g).f(bitmap, kv2Var);
    }

    @Override
    public final boolean o() {
        return this.k;
    }

    @Override
    public final void p(iqb iqbVar) {
        this.h = iqbVar;
        qef qefVar = this.g;
        if (qefVar != null) {
            ((xg3) qefVar).j(iqbVar);
        }
    }

    @Override
    public final void q(int i) {
        this.g.getClass();
        ((xg3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        qef qefVar = this.g;
        if (qefVar != null) {
            ((xg3) qefVar).i();
        }
        this.j = true;
    }

    @Override
    public final void e() {
    }
}
