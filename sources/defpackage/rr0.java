package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class rr0 {
    public final RectF a = new RectF();
    public final go b;
    public final go c;
    public final go d;
    public final go e;
    public final en f;
    public final en g;
    public final go h;
    public final go i;
    public final p71 j;
    public final Paint k;
    public final hp l;
    public int m;
    public final e4a n;
    public final lm2 o;
    public final dh1 p;

    public rr0(tr0 tr0Var) {
        d93 d93Var = d93.h;
        this.b = new go(tr0Var, 0L, 320L, d93Var);
        this.c = new go(tr0Var, 0L, 320L, d93Var);
        this.d = new go(tr0Var, 0L, 320L, d93Var);
        this.e = new go(tr0Var, 0L, 320L, d93Var);
        this.f = new en(tr0Var, 320L, d93Var, 0);
        this.g = new en(tr0Var, 320L, d93Var, 0);
        this.h = new go(tr0Var, 0L, 320L, d93Var);
        this.i = new go(tr0Var, 0L, 320L, d93Var);
        this.j = new p71(tr0Var);
        this.k = new Paint(1);
        hp hpVar = new hp(true, false, true);
        this.l = hpVar;
        e4a W = ord.W(0, 9, 9);
        this.n = W;
        lm2 lm2Var = new lm2(-1);
        this.o = lm2Var;
        dh1 dh1Var = new dh1();
        this.p = dh1Var;
        hpVar.b = 17;
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.N = an.q.x << 2;
        hpVar.q(true);
        hpVar.setCallback(tr0Var);
        lm2Var.setCallback(tr0Var);
        W.setCallback(tr0Var);
        dh1Var.l = true;
        dh1Var.m = 2.0f;
    }
}
