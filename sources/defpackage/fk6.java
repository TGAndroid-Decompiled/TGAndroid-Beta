package defpackage;

import android.os.Build;
public final class fk6 implements Runnable {
    public final byte a;
    public final kk6 b;

    public fk6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void run() {
        o05 o05Var;
        r05[] r05VarArr;
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (o05Var = kk6Var.X) != null) {
                    o05Var.c.d = 0L;
                    kk6Var.Y.c.d = 0L;
                    kk6Var.b0();
                    return;
                }
                return;
            case 1:
                kk6Var.n0();
                return;
            case 2:
                k91.i0(kk6Var);
                return;
            case 3:
                kk6Var.o0();
                return;
            case 4:
                new cn7(kk6Var, kk6Var.getParentActivity()).show();
                return;
            case 5:
                kk6Var.presentFragment(new k91(ks2.l("needFinishFragment", false)));
                return;
            case 6:
                kk6Var.f0();
                return;
            case 7:
                kk6Var.g0(false);
                return;
            case 8:
                if (kk6Var.getParentActivity() != null && (r05VarArr = kk6Var.O) != null) {
                    r05 r05Var = r05VarArr[5];
                    float width = ((r05Var.getWidth() / 2.0f) + (kk6Var.b.getWidth() - ((r05Var.getX() + kk6Var.J.getX()) + r05Var.getWidth()))) / gl.p;
                    jh5 jh5Var = new jh5(kk6Var.getParentActivity(), 3);
                    kk6Var.U = jh5Var;
                    jh5Var.setTranslationY(gl.M(4.0f) + (-kk6Var.P));
                    kk6Var.U.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                    kk6Var.U.q(false);
                    kk6Var.U.j(true);
                    kk6Var.U.u(sc6.M0(2131743946, null));
                    kk6Var.U.o(1.0f, (-width) + 7.33f);
                    kk6Var.b.addView(kk6Var.U, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    jh5 jh5Var2 = kk6Var.U;
                    jh5Var2.r0 = new fk6(kk6Var, (byte) 9);
                    jh5Var2.d = 8000L;
                    jh5Var2.w();
                    lh5.r.b();
                    return;
                }
                return;
            default:
                gl.C2(kk6Var.U);
                return;
        }
    }
}
