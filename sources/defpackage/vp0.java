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
    public final tj2 o;
    public final hf1 p;

    public vp0(xp0 xp0Var) {
        k63 k63Var = k63.h;
        this.b = new um(xp0Var, 0L, 320L, k63Var);
        this.c = new um(xp0Var, 0L, 320L, k63Var);
        this.d = new um(xp0Var, 0L, 320L, k63Var);
        this.e = new um(xp0Var, 0L, 320L, k63Var);
        this.f = new tl(xp0Var, 320L, k63Var, 0);
        this.g = new tl(xp0Var, 320L, k63Var, 0);
        this.h = new um(xp0Var, 0L, 320L, k63Var);
        this.i = new um(xp0Var, 0L, 320L, k63Var);
        this.j = new u51(xp0Var);
        this.k = new Paint(1);
        un unVar = new un(true, false, true);
        this.l = unVar;
        fg0 Y = wtb.Y(0, 9, 9);
        this.n = Y;
        tj2 tj2Var = new tj2(-1);
        this.o = tj2Var;
        hf1 hf1Var = new hf1();
        this.p = hf1Var;
        unVar.b = 17;
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.N = pl.q.x << 2;
        unVar.q(true);
        unVar.setCallback(xp0Var);
        tj2Var.setCallback(xp0Var);
        Y.setCallback(xp0Var);
        hf1Var.l = true;
        hf1Var.m = 2.0f;
    }
}
