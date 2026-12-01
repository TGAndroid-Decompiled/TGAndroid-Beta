package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class ip0 {
    public final RectF a = new RectF();
    public final lm b;
    public final lm c;
    public final lm d;
    public final lm e;
    public final kl f;
    public final kl g;
    public final lm h;
    public final lm i;
    public final h51 j;
    public final Paint k;
    public final gn l;
    public int m;
    public final rf0 n;
    public final fj2 o;
    public final te1 p;

    public ip0(kp0 kp0Var) {
        q53 q53Var = q53.h;
        this.b = new lm(kp0Var, 0L, 320L, q53Var);
        this.c = new lm(kp0Var, 0L, 320L, q53Var);
        this.d = new lm(kp0Var, 0L, 320L, q53Var);
        this.e = new lm(kp0Var, 0L, 320L, q53Var);
        this.f = new kl(kp0Var, 320L, q53Var, 0);
        this.g = new kl(kp0Var, 320L, q53Var, 0);
        this.h = new lm(kp0Var, 0L, 320L, q53Var);
        this.i = new lm(kp0Var, 0L, 320L, q53Var);
        this.j = new h51(kp0Var);
        this.k = new Paint(1);
        gn gnVar = new gn(true, false, true);
        this.l = gnVar;
        rf0 Y = zsb.Y(0, 9, 9);
        this.n = Y;
        fj2 fj2Var = new fj2(-1);
        this.o = fj2Var;
        te1 te1Var = new te1();
        this.p = te1Var;
        gnVar.b = 17;
        gnVar.w(gl.M(14.0f));
        gnVar.x(gl.o());
        gnVar.N = gl.q.x << 2;
        gnVar.q(true);
        gnVar.setCallback(kp0Var);
        fj2Var.setCallback(kp0Var);
        Y.setCallback(kp0Var);
        te1Var.l = true;
        te1Var.m = 2.0f;
    }
}
