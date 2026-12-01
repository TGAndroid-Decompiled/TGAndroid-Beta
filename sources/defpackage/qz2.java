package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class qz2 implements rs4, uv7 {
    public final vz2 a;

    public qz2(vz2 vz2Var) {
        this.a = vz2Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, gl.M(144.0f));
        if (i > 0) {
            min -= gl.M(8.0f);
        }
        vz2 vz2Var = this.a;
        if (vz2Var.c2 != min) {
            vz2Var.c2 = min;
            vz2Var.O1.a(min);
            vz2Var.Y1.postOnAnimation(new od2(vz2Var, (byte) 20));
        }
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        boolean z;
        WindowInsets g = e8dVar.g();
        vz2 vz2Var = this.a;
        vz2Var.m0(g);
        qm0 qm0Var = vz2Var.P1;
        if (e8dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        qm0Var.a(z, true);
        return e8d.b;
    }
}
