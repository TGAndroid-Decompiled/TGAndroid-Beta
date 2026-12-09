package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class fq0 {
    public final RectF a = new RectF();
    public final gn b;
    public final gn c;
    public final gn d;
    public final gn e;
    public final fm f;
    public final fm g;
    public final gn h;
    public final gn i;
    public final e61 j;
    public final Paint k;
    public final ho l;
    public int m;
    public final pg0 n;
    public final bk2 o;
    public final qf1 p;

    public fq0(hq0 hq0Var) {
        t63 t63Var = t63.h;
        this.b = new gn(hq0Var, 0L, 320L, t63Var);
        this.c = new gn(hq0Var, 0L, 320L, t63Var);
        this.d = new gn(hq0Var, 0L, 320L, t63Var);
        this.e = new gn(hq0Var, 0L, 320L, t63Var);
        this.f = new fm(hq0Var, 320L, t63Var, 0);
        this.g = new fm(hq0Var, 320L, t63Var, 0);
        this.h = new gn(hq0Var, 0L, 320L, t63Var);
        this.i = new gn(hq0Var, 0L, 320L, t63Var);
        this.j = new e61(hq0Var);
        this.k = new Paint(1);
        ho hoVar = new ho(true, false, true);
        this.l = hoVar;
        pg0 Y = nwb.Y(0, 9, 9);
        this.n = Y;
        bk2 bk2Var = new bk2(-1);
        this.o = bk2Var;
        qf1 qf1Var = new qf1();
        this.p = qf1Var;
        hoVar.b = 17;
        hoVar.w(bm.M(14.0f));
        hoVar.x(bm.o());
        hoVar.N = bm.q.x << 2;
        hoVar.q(true);
        hoVar.setCallback(hq0Var);
        bk2Var.setCallback(hq0Var);
        Y.setCallback(hq0Var);
        qf1Var.l = true;
        qf1Var.m = 2.0f;
    }
}
