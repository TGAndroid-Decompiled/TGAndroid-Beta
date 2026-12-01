package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class qx6 extends iz6 {
    public final byte a;
    public final cp b;

    public qx6(cp cpVar, byte b) {
        this.a = b;
        this.b = cpVar;
    }

    @Override
    public final void d(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((py6) cpVar).e();
                return;
            case 3:
                ((az6) cpVar).n();
                return;
        }
    }

    @Override
    public final void e(nz6 nz6Var) {
        tq3 b;
        cz6 cz6Var;
        byte b2 = this.a;
        cp cpVar = this.b;
        switch (b2) {
            case 0:
                ((tx6) cpVar).f();
                return;
            case 1:
                ((fy6) cpVar).q(true);
                return;
            case 2:
                ((py6) cpVar).e();
                return;
            default:
                az6 az6Var = (az6) cpVar;
                if (nz6Var == az6Var.r && nz6.a() != null) {
                    mz6 mz6Var = nz6Var.a;
                    pz6.b();
                    for (nz6 nz6Var2 : DesugarCollections.unmodifiableList(mz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(az6Var.r.v).contains(nz6Var2) && (b = az6Var.r.b(nz6Var2)) != null && (cz6Var = (cz6) b.a) != null && cz6Var.d && !az6Var.w.contains(nz6Var2)) {
                            az6Var.o();
                            az6Var.l();
                            return;
                        }
                    }
                }
                az6Var.n();
                return;
        }
    }

    @Override
    public final void f(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((py6) cpVar).e();
                return;
            case 3:
                ((az6) cpVar).n();
                return;
        }
    }

    @Override
    public final void g(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((py6) cpVar).dismiss();
                return;
            case 3:
                az6 az6Var = (az6) cpVar;
                az6Var.r = nz6Var;
                az6Var.o();
                az6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ((fy6) cpVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((az6) cpVar).n();
                return;
        }
    }

    @Override
    public final void k(nz6 nz6Var) {
        sy6 sy6Var;
        boolean z;
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                fy6 fy6Var = (fy6) cpVar;
                SeekBar seekBar = (SeekBar) fy6Var.i0.get(nz6Var);
                int i = nz6Var.p;
                short s = fy6.G0;
                if (seekBar != null && fy6Var.d0 != nz6Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = az6.k0;
                az6 az6Var = (az6) cpVar;
                if (az6Var.N != nz6Var && (sy6Var = (sy6) az6Var.M.get(nz6Var.c)) != null) {
                    int i3 = sy6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sy6Var.u(z);
                    sy6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
