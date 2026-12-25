package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class h77 extends z87 {
    public final byte a;
    public final er b;

    public h77(er erVar, byte b) {
        this.a = b;
        this.b = erVar;
    }

    @Override
    public final void d(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((g87) erVar).e();
                return;
            case 3:
                ((r87) erVar).n();
                return;
        }
    }

    @Override
    public final void e(e97 e97Var) {
        ci3 b;
        t87 t87Var;
        byte b2 = this.a;
        er erVar = this.b;
        switch (b2) {
            case 0:
                ((k77) erVar).f();
                return;
            case 1:
                ((w77) erVar).q(true);
                return;
            case 2:
                ((g87) erVar).e();
                return;
            default:
                r87 r87Var = (r87) erVar;
                if (e97Var == r87Var.r && e97.a() != null) {
                    d97 d97Var = e97Var.a;
                    g97.b();
                    for (e97 e97Var2 : DesugarCollections.unmodifiableList(d97Var.b)) {
                        if (!DesugarCollections.unmodifiableList(r87Var.r.v).contains(e97Var2) && (b = r87Var.r.b(e97Var2)) != null && (t87Var = (t87) b.a) != null && t87Var.d && !r87Var.w.contains(e97Var2)) {
                            r87Var.o();
                            r87Var.l();
                            return;
                        }
                    }
                }
                r87Var.n();
                return;
        }
    }

    @Override
    public final void f(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((g87) erVar).e();
                return;
            case 3:
                ((r87) erVar).n();
                return;
        }
    }

    @Override
    public final void g(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((g87) erVar).dismiss();
                return;
            case 3:
                r87 r87Var = (r87) erVar;
                r87Var.r = e97Var;
                r87Var.o();
                r87Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                ((w77) erVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((r87) erVar).n();
                return;
        }
    }

    @Override
    public final void k(e97 e97Var) {
        j87 j87Var;
        boolean z;
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                w77 w77Var = (w77) erVar;
                SeekBar seekBar = (SeekBar) w77Var.l0.get(e97Var);
                int i = e97Var.p;
                short s = w77.J0;
                if (seekBar != null && w77Var.g0 != e97Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = r87.n0;
                r87 r87Var = (r87) erVar;
                if (r87Var.Q != e97Var && (j87Var = (j87) r87Var.P.get(e97Var.c)) != null) {
                    int i3 = j87Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j87Var.u(z);
                    j87Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
