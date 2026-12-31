package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class lq0 {
    public final RectF a = new RectF();
    public final un b;
    public final un c;
    public final un d;
    public final un e;
    public final tm f;
    public final tm g;
    public final un h;
    public final un i;
    public final a61 j;
    public final Paint k;
    public final wo l;
    public int m;
    public final rq9 n;
    public final mi2 o;
    public final gf1 p;

    public lq0(nq0 nq0Var) {
        t43 t43Var = t43.h;
        this.b = new un(nq0Var, 0L, 320L, t43Var);
        this.c = new un(nq0Var, 0L, 320L, t43Var);
        this.d = new un(nq0Var, 0L, 320L, t43Var);
        this.e = new un(nq0Var, 0L, 320L, t43Var);
        this.f = new tm(nq0Var, 320L, t43Var, 0);
        this.g = new tm(nq0Var, 320L, t43Var, 0);
        this.h = new un(nq0Var, 0L, 320L, t43Var);
        this.i = new un(nq0Var, 0L, 320L, t43Var);
        this.j = new a61(nq0Var);
        this.k = new Paint(1);
        wo woVar = new wo(true, false, true);
        this.l = woVar;
        rq9 W = ave.W(0, 9, 9);
        this.n = W;
        mi2 mi2Var = new mi2(-1);
        this.o = mi2Var;
        gf1 gf1Var = new gf1();
        this.p = gf1Var;
        woVar.b = 17;
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.N = pm.q.x << 2;
        woVar.q(true);
        woVar.setCallback(nq0Var);
        mi2Var.setCallback(nq0Var);
        W.setCallback(nq0Var);
        gf1Var.l = true;
        gf1Var.m = 2.0f;
    }
}
