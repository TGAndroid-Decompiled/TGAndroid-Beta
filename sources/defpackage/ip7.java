package defpackage;

import android.view.View;
public final class ip7 implements xa9, vv7 {
    public final hq7 a;

    public ip7(hq7 hq7Var) {
        this.a = hq7Var;
    }

    @Override
    public final void e() {
        this.a.w1();
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        int i = I0.d;
        hq7 hq7Var = this.a;
        hq7Var.H = i;
        hq7Var.Q = f8dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        hq7Var.r1(false);
        view.post(new kp7(hq7Var, (byte) 2));
        return f8d.b;
    }
}
