package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class iy6 extends b07 {
    public final byte a;
    public final pp b;

    public iy6(pp ppVar, byte b) {
        this.a = b;
        this.b = ppVar;
    }

    @Override
    public final void d(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((iz6) ppVar).e();
                return;
            case 3:
                ((tz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void e(g07 g07Var) {
        nz3 b;
        vz6 vz6Var;
        byte b2 = this.a;
        pp ppVar = this.b;
        switch (b2) {
            case 0:
                ((ly6) ppVar).f();
                return;
            case 1:
                ((yy6) ppVar).q(true);
                return;
            case 2:
                ((iz6) ppVar).e();
                return;
            default:
                tz6 tz6Var = (tz6) ppVar;
                if (g07Var == tz6Var.r && g07.a() != null) {
                    f07 f07Var = g07Var.a;
                    i07.b();
                    for (g07 g07Var2 : DesugarCollections.unmodifiableList(f07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(tz6Var.r.v).contains(g07Var2) && (b = tz6Var.r.b(g07Var2)) != null && (vz6Var = (vz6) b.b) != null && vz6Var.d && !tz6Var.w.contains(g07Var2)) {
                            tz6Var.o();
                            tz6Var.l();
                            return;
                        }
                    }
                }
                tz6Var.n();
                return;
        }
    }

    @Override
    public final void f(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((iz6) ppVar).e();
                return;
            case 3:
                ((tz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void g(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((iz6) ppVar).dismiss();
                return;
            case 3:
                tz6 tz6Var = (tz6) ppVar;
                tz6Var.r = g07Var;
                tz6Var.o();
                tz6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                ((yy6) ppVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((tz6) ppVar).n();
                return;
        }
    }

    @Override
    public final void k(g07 g07Var) {
        lz6 lz6Var;
        boolean z;
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                yy6 yy6Var = (yy6) ppVar;
                SeekBar seekBar = (SeekBar) yy6Var.i0.get(g07Var);
                int i = g07Var.p;
                short s = yy6.G0;
                if (seekBar != null && yy6Var.d0 != g07Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = tz6.k0;
                tz6 tz6Var = (tz6) ppVar;
                if (tz6Var.N != g07Var && (lz6Var = (lz6) tz6Var.M.get(g07Var.c)) != null) {
                    int i3 = lz6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lz6Var.u(z);
                    lz6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
