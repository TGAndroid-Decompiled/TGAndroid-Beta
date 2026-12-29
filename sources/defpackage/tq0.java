package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class tq0 {
    public final RectF a = new RectF();
    public final sn b;
    public final sn c;
    public final sn d;
    public final sn e;
    public final rm f;
    public final rm g;
    public final sn h;
    public final sn i;
    public final m61 j;
    public final Paint k;
    public final uo l;
    public int m;
    public final qw9 n;
    public final yj2 o;
    public final vf1 p;

    public tq0(vq0 vq0Var) {
        i63 i63Var = i63.h;
        this.b = new sn(vq0Var, 0L, 320L, i63Var);
        this.c = new sn(vq0Var, 0L, 320L, i63Var);
        this.d = new sn(vq0Var, 0L, 320L, i63Var);
        this.e = new sn(vq0Var, 0L, 320L, i63Var);
        this.f = new rm(vq0Var, 320L, i63Var, 0);
        this.g = new rm(vq0Var, 320L, i63Var, 0);
        this.h = new sn(vq0Var, 0L, 320L, i63Var);
        this.i = new sn(vq0Var, 0L, 320L, i63Var);
        this.j = new m61(vq0Var);
        this.k = new Paint(1);
        uo uoVar = new uo(true, false, true);
        this.l = uoVar;
        qw9 W = yle.W(0, 9, 9);
        this.n = W;
        yj2 yj2Var = new yj2(-1);
        this.o = yj2Var;
        vf1 vf1Var = new vf1();
        this.p = vf1Var;
        uoVar.b = 17;
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        uoVar.N = nm.q.x << 2;
        uoVar.q(true);
        uoVar.setCallback(vq0Var);
        yj2Var.setCallback(vq0Var);
        W.setCallback(vq0Var);
        vf1Var.l = true;
        vf1Var.m = 2.0f;
    }
}
