package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class jua implements ebf {
    public final Context a;
    public final saf b;
    public final wn2 c;
    public final dbf d;
    public final Executor e;
    public final boolean f;
    public uaf g;
    public aob h;
    public dv5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public jua(Context context, saf safVar, wn2 wn2Var, dbf dbfVar, Executor executor, boolean z) {
        this.a = context;
        this.b = safVar;
        this.c = wn2Var;
        this.d = dbfVar;
        this.e = executor;
        xr4 xr4Var = dv5.b;
        this.i = oh9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void d() {
        uaf uafVar = this.g;
        uafVar.getClass();
        wg3 wg3Var = (wg3) uafVar;
        gj9 gj9Var = wg3Var.v;
        if (gj9Var != null) {
            if (gj9Var.j == 0) {
                return;
            }
            wg3Var.g.f(new pg3(wg3Var, (byte) 0), true);
            return;
        }
        qwf.c("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final boolean f(int i) {
        this.g.getClass();
        return ((wg3) this.g).g();
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((wg3) this.g).e();
    }

    @Override
    public final int g(int i) {
        this.g.getClass();
        vs2 vs2Var = (vs2) ((wg3) this.g).f.j;
        if (vs2Var != null) {
            return vs2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.i = dv5.q(list);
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
        evh.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        evh.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        uaf a = this.b.a(this.a, this.c, this.f, new ti2(this));
        this.g = a;
        aob aobVar = this.h;
        if (aobVar != null) {
            ((wg3) a).j(aobVar);
        }
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((wg3) this.g).f.h;
        String str = t7f.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return ((bx5) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        this.g.getClass();
        wg3 wg3Var = (wg3) this.g;
        evh.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !wg3Var.j);
        wg3Var.g.g(new ig3(wg3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, dt4 dt4Var, List list, long j) {
        this.g.getClass();
        uaf uafVar = this.g;
        ?? wu5Var = new wu5(4);
        wu5Var.d(list);
        wu5Var.d(this.i);
        ((wg3) uafVar).h(i2, j, dt4Var, wu5Var.g());
    }

    @Override
    public final void m(k4i k4iVar) {
        evh.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", k4iVar.equals(k4i.e));
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, jv2 jv2Var) {
        this.g.getClass();
        return ((wg3) this.g).f(bitmap, jv2Var);
    }

    @Override
    public final boolean o() {
        return this.k;
    }

    @Override
    public final void p(aob aobVar) {
        this.h = aobVar;
        uaf uafVar = this.g;
        if (uafVar != null) {
            ((wg3) uafVar).j(aobVar);
        }
    }

    @Override
    public final void q(int i) {
        this.g.getClass();
        ((wg3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        uaf uafVar = this.g;
        if (uafVar != null) {
            ((wg3) uafVar).i();
        }
        this.j = true;
    }

    @Override
    public final void e() {
    }
}
