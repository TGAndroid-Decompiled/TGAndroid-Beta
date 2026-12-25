package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class vr0 {
    public final RectF a = new RectF();
    public final io b;
    public final io c;
    public final io d;
    public final io e;
    public final gn f;
    public final gn g;
    public final io h;
    public final io i;
    public final t71 j;
    public final Paint k;
    public final jp l;
    public int m;
    public final k3a n;
    public final rm2 o;
    public final hh1 p;

    public vr0(xr0 xr0Var) {
        k93 k93Var = k93.h;
        this.b = new io(xr0Var, 0L, 320L, k93Var);
        this.c = new io(xr0Var, 0L, 320L, k93Var);
        this.d = new io(xr0Var, 0L, 320L, k93Var);
        this.e = new io(xr0Var, 0L, 320L, k93Var);
        this.f = new gn(xr0Var, 320L, k93Var, 0);
        this.g = new gn(xr0Var, 320L, k93Var, 0);
        this.h = new io(xr0Var, 0L, 320L, k93Var);
        this.i = new io(xr0Var, 0L, 320L, k93Var);
        this.j = new t71(xr0Var);
        this.k = new Paint(1);
        jp jpVar = new jp(true, false, true);
        this.l = jpVar;
        k3a W = d7c.W(0, 9, 9);
        this.n = W;
        rm2 rm2Var = new rm2(-1);
        this.o = rm2Var;
        hh1 hh1Var = new hh1();
        this.p = hh1Var;
        jpVar.b = 17;
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        jpVar.N = cn.q.x << 2;
        jpVar.q(true);
        jpVar.setCallback(xr0Var);
        rm2Var.setCallback(xr0Var);
        W.setCallback(xr0Var);
        hh1Var.l = true;
        hh1Var.m = 2.0f;
    }
}
