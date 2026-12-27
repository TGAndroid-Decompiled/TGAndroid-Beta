package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class k5b implements tke {
    public final Context a;
    public final hke b;
    public final lq2 c;
    public final ske d;
    public final Executor e;
    public final boolean f;
    public jke g;
    public yzb h;
    public t06 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public k5b(Context context, hke hkeVar, lq2 lq2Var, ske skeVar, Executor executor, boolean z) {
        this.a = context;
        this.b = hkeVar;
        this.c = lq2Var;
        this.d = skeVar;
        this.e = executor;
        vv4 vv4Var = t06.b;
        this.i = tq9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void d() {
        jke jkeVar = this.g;
        jkeVar.getClass();
        rj3 rj3Var = (rj3) jkeVar;
        ks9 ks9Var = rj3Var.v;
        if (ks9Var != null) {
            if (ks9Var.j == 0) {
                return;
            }
            rj3Var.g.f(new kj3(rj3Var, (byte) 0), true);
            return;
        }
        y5f.c("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final boolean f(int i) {
        this.g.getClass();
        return ((rj3) this.g).g();
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((rj3) this.g).e();
    }

    @Override
    public final int g(int i) {
        this.g.getClass();
        kv2 kv2Var = (kv2) ((rj3) this.g).f.j;
        if (kv2Var != null) {
            return kv2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.i = t06.q(list);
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
        i4h.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        i4h.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        jke a = this.b.a(this.a, this.c, this.f, new gl2(this));
        this.g = a;
        yzb yzbVar = this.h;
        if (yzbVar != null) {
            ((rj3) a).j(yzbVar);
        }
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((rj3) this.g).f.h;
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
        this.g.getClass();
        rj3 rj3Var = (rj3) this.g;
        i4h.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !rj3Var.j);
        rj3Var.g.g(new dj3(rj3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, cx4 cx4Var, List list, long j) {
        this.g.getClass();
        jke jkeVar = this.g;
        ?? m06Var = new m06(4);
        m06Var.d(list);
        m06Var.d(this.i);
        ((rj3) jkeVar).h(i2, j, cx4Var, m06Var.g());
    }

    @Override
    public final void m(ceh cehVar) {
        i4h.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", cehVar.equals(ceh.e));
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, by2 by2Var) {
        this.g.getClass();
        return ((rj3) this.g).f(bitmap, by2Var);
    }

    @Override
    public final boolean o() {
        return this.k;
    }

    @Override
    public final void p(yzb yzbVar) {
        this.h = yzbVar;
        jke jkeVar = this.g;
        if (jkeVar != null) {
            ((rj3) jkeVar).j(yzbVar);
        }
    }

    @Override
    public final void q(int i) {
        this.g.getClass();
        ((rj3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        jke jkeVar = this.g;
        if (jkeVar != null) {
            ((rj3) jkeVar).i();
        }
        this.j = true;
    }

    @Override
    public final void e() {
    }
}
