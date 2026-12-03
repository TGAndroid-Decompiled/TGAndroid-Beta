package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class hy6 extends a07 {
    public final byte a;
    public final pp b;

    public hy6(pp ppVar, byte b) {
        this.a = b;
        this.b = ppVar;
    }

    @Override
    public final void d(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((hz6) ppVar).e();
                return;
            case 3:
                ((sz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void e(f07 f07Var) {
        nz3 b;
        uz6 uz6Var;
        byte b2 = this.a;
        pp ppVar = this.b;
        switch (b2) {
            case 0:
                ((ky6) ppVar).f();
                return;
            case 1:
                ((xy6) ppVar).q(true);
                return;
            case 2:
                ((hz6) ppVar).e();
                return;
            default:
                sz6 sz6Var = (sz6) ppVar;
                if (f07Var == sz6Var.r && f07.a() != null) {
                    e07 e07Var = f07Var.a;
                    h07.b();
                    for (f07 f07Var2 : DesugarCollections.unmodifiableList(e07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(sz6Var.r.v).contains(f07Var2) && (b = sz6Var.r.b(f07Var2)) != null && (uz6Var = (uz6) b.b) != null && uz6Var.d && !sz6Var.w.contains(f07Var2)) {
                            sz6Var.o();
                            sz6Var.l();
                            return;
                        }
                    }
                }
                sz6Var.n();
                return;
        }
    }

    @Override
    public final void f(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((hz6) ppVar).e();
                return;
            case 3:
                ((sz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void g(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((hz6) ppVar).dismiss();
                return;
            case 3:
                sz6 sz6Var = (sz6) ppVar;
                sz6Var.r = f07Var;
                sz6Var.o();
                sz6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                ((xy6) ppVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((sz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void k(f07 f07Var) {
        kz6 kz6Var;
        boolean z;
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                xy6 xy6Var = (xy6) ppVar;
                SeekBar seekBar = (SeekBar) xy6Var.i0.get(f07Var);
                int i = f07Var.p;
                short s = xy6.G0;
                if (seekBar != null && xy6Var.d0 != f07Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = sz6.k0;
                sz6 sz6Var = (sz6) ppVar;
                if (sz6Var.N != f07Var && (kz6Var = (kz6) sz6Var.M.get(f07Var.c)) != null) {
                    int i3 = kz6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kz6Var.u(z);
                    kz6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
