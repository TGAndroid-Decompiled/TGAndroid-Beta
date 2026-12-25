package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class s4b implements c0d {
    public final Context a;
    public final qzc b;
    public final rq2 c;
    public final b0d d;
    public final Executor e;
    public final boolean f;
    public szc g;
    public yyb h;
    public x06 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public s4b(Context context, qzc qzcVar, rq2 rq2Var, b0d b0dVar, Executor executor, boolean z) {
        this.a = context;
        this.b = qzcVar;
        this.c = rq2Var;
        this.d = b0dVar;
        this.e = executor;
        zv4 zv4Var = x06.b;
        this.i = zp9.e;
        this.f = z;
        this.l = -1;
    }

    @Override
    public final void d() {
        szc szcVar = this.g;
        szcVar.getClass();
        yj3 yj3Var = (yj3) szcVar;
        qr9 qr9Var = yj3Var.v;
        if (qr9Var != null) {
            if (qr9Var.j == 0) {
                return;
            }
            yj3Var.g.f(new rj3(yj3Var, (byte) 0), true);
            return;
        }
        bid.c("Replaying when enableReplayableCache is set to false");
    }

    @Override
    public final boolean f(int i) {
        this.g.getClass();
        return ((yj3) this.g).g();
    }

    @Override
    public final void flush() {
        this.g.getClass();
        ((yj3) this.g).e();
    }

    @Override
    public final int g(int i) {
        this.g.getClass();
        qv2 qv2Var = (qv2) ((yj3) this.g).f.j;
        if (qv2Var != null) {
            return qv2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.i = x06.q(list);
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
        tjf.q(z);
        if (this.l == -1) {
            z2 = true;
        }
        tjf.p("This VideoGraph supports only one input.", z2);
        this.l = i;
        szc a = this.b.a(this.a, this.c, this.f, new nl2(this));
        this.g = a;
        yyb yybVar = this.h;
        if (yybVar != null) {
            ((yj3) a).j(yybVar);
        }
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((yj3) this.g).f.h;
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
        this.g.getClass();
        yj3 yj3Var = (yj3) this.g;
        tjf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !yj3Var.j);
        yj3Var.g.g(new kj3(yj3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, gx4 gx4Var, List list, long j) {
        this.g.getClass();
        szc szcVar = this.g;
        ?? q06Var = new q06(4);
        q06Var.d(list);
        q06Var.d(this.i);
        ((yj3) szcVar).h(i2, j, gx4Var, q06Var.g());
    }

    @Override
    public final void m(ntf ntfVar) {
        tjf.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", ntfVar.equals(ntf.e));
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, hy2 hy2Var) {
        this.g.getClass();
        return ((yj3) this.g).f(bitmap, hy2Var);
    }

    @Override
    public final boolean o() {
        return this.k;
    }

    @Override
    public final void p(yyb yybVar) {
        this.h = yybVar;
        szc szcVar = this.g;
        if (szcVar != null) {
            ((yj3) szcVar).j(yybVar);
        }
    }

    @Override
    public final void q(int i) {
        this.g.getClass();
        ((yj3) this.g).k();
    }

    @Override
    public final void release() {
        if (this.j) {
            return;
        }
        szc szcVar = this.g;
        if (szcVar != null) {
            ((yj3) szcVar).i();
        }
        this.j = true;
    }

    @Override
    public final void e() {
    }
}
