package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class cy6 extends sz6 {
    public final byte a;
    public final rq b;

    public cy6(rq rqVar, byte b) {
        this.a = b;
        this.b = rqVar;
    }

    @Override
    public final void d(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((az6) rqVar).e();
                return;
            case 3:
                ((lz6) rqVar).n();
                return;
        }
    }

    @Override
    public final void e(xz6 xz6Var) {
        ej4 b;
        nz6 nz6Var;
        byte b2 = this.a;
        rq rqVar = this.b;
        switch (b2) {
            case 0:
                ((fy6) rqVar).f();
                return;
            case 1:
                ((qy6) rqVar).q(true);
                return;
            case 2:
                ((az6) rqVar).e();
                return;
            default:
                lz6 lz6Var = (lz6) rqVar;
                if (xz6Var == lz6Var.r && xz6.a() != null) {
                    wz6 wz6Var = xz6Var.a;
                    zz6.b();
                    for (xz6 xz6Var2 : DesugarCollections.unmodifiableList(wz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(lz6Var.r.v).contains(xz6Var2) && (b = lz6Var.r.b(xz6Var2)) != null && (nz6Var = (nz6) b.b) != null && nz6Var.d && !lz6Var.w.contains(xz6Var2)) {
                            lz6Var.o();
                            lz6Var.l();
                            return;
                        }
                    }
                }
                lz6Var.n();
                return;
        }
    }

    @Override
    public final void f(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((az6) rqVar).e();
                return;
            case 3:
                ((lz6) rqVar).n();
                return;
        }
    }

    @Override
    public final void g(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((az6) rqVar).dismiss();
                return;
            case 3:
                lz6 lz6Var = (lz6) rqVar;
                lz6Var.r = xz6Var;
                lz6Var.o();
                lz6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                ((qy6) rqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((lz6) rqVar).n();
                return;
        }
    }

    @Override
    public final void k(xz6 xz6Var) {
        dz6 dz6Var;
        boolean z;
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                qy6 qy6Var = (qy6) rqVar;
                SeekBar seekBar = (SeekBar) qy6Var.l0.get(xz6Var);
                int i = xz6Var.p;
                short s = qy6.J0;
                if (seekBar != null && qy6Var.g0 != xz6Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = lz6.n0;
                lz6 lz6Var = (lz6) rqVar;
                if (lz6Var.Q != xz6Var && (dz6Var = (dz6) lz6Var.P.get(xz6Var.c)) != null) {
                    int i3 = dz6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dz6Var.u(z);
                    dz6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
