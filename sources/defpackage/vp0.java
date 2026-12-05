package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class vp0 {
    public final RectF a = new RectF();
    public final um b;
    public final um c;
    public final um d;
    public final um e;
    public final tl f;
    public final tl g;
    public final um h;
    public final um i;
    public final u51 j;
    public final Paint k;
    public final un l;
    public int m;
    public final fg0 n;
    public final sj2 o;
    public final gf1 p;

    public vp0(xp0 xp0Var) {
        j63 j63Var = j63.h;
        this.b = new um(xp0Var, 0L, 320L, j63Var);
        this.c = new um(xp0Var, 0L, 320L, j63Var);
        this.d = new um(xp0Var, 0L, 320L, j63Var);
        this.e = new um(xp0Var, 0L, 320L, j63Var);
        this.f = new tl(xp0Var, 320L, j63Var, 0);
        this.g = new tl(xp0Var, 320L, j63Var, 0);
        this.h = new um(xp0Var, 0L, 320L, j63Var);
        this.i = new um(xp0Var, 0L, 320L, j63Var);
        this.j = new u51(xp0Var);
        this.k = new Paint(1);
        un unVar = new un(true, false, true);
        this.l = unVar;
        fg0 Y = lvb.Y(0, 9, 9);
        this.n = Y;
        sj2 sj2Var = new sj2(-1);
        this.o = sj2Var;
        gf1 gf1Var = new gf1();
        this.p = gf1Var;
        unVar.b = 17;
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.N = pl.q.x << 2;
        unVar.q(true);
        unVar.setCallback(xp0Var);
        sj2Var.setCallback(xp0Var);
        Y.setCallback(xp0Var);
        gf1Var.l = true;
        gf1Var.m = 2.0f;
    }
}
