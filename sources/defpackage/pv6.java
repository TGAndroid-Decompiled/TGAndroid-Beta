package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class pv6 extends ix6 {
    public final byte a;
    public final dp b;

    public pv6(dp dpVar, byte b) {
        this.a = b;
        this.b = dpVar;
    }

    @Override
    public final void d(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((pw6) dpVar).e();
                return;
            case 3:
                ((ax6) dpVar).n();
                return;
        }
    }

    @Override
    public final void e(nx6 nx6Var) {
        e44 b;
        cx6 cx6Var;
        byte b2 = this.a;
        dp dpVar = this.b;
        switch (b2) {
            case 0:
                ((sv6) dpVar).f();
                return;
            case 1:
                ((fw6) dpVar).q(true);
                return;
            case 2:
                ((pw6) dpVar).e();
                return;
            default:
                ax6 ax6Var = (ax6) dpVar;
                if (nx6Var == ax6Var.r && nx6.a() != null) {
                    mx6 mx6Var = nx6Var.a;
                    px6.b();
                    for (nx6 nx6Var2 : DesugarCollections.unmodifiableList(mx6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(ax6Var.r.v).contains(nx6Var2) && (b = ax6Var.r.b(nx6Var2)) != null && (cx6Var = (cx6) b.b) != null && cx6Var.d && !ax6Var.w.contains(nx6Var2)) {
                            ax6Var.o();
                            ax6Var.l();
                            return;
                        }
                    }
                }
                ax6Var.n();
                return;
        }
    }

    @Override
    public final void f(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((pw6) dpVar).e();
                return;
            case 3:
                ((ax6) dpVar).n();
                return;
        }
    }

    @Override
    public final void g(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((pw6) dpVar).dismiss();
                return;
            case 3:
                ax6 ax6Var = (ax6) dpVar;
                ax6Var.r = nx6Var;
                ax6Var.o();
                ax6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                ((fw6) dpVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((ax6) dpVar).n();
                return;
        }
    }

    @Override
    public final void k(nx6 nx6Var) {
        sw6 sw6Var;
        boolean z;
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                fw6 fw6Var = (fw6) dpVar;
                SeekBar seekBar = (SeekBar) fw6Var.i0.get(nx6Var);
                int i = nx6Var.p;
                short s = fw6.G0;
                if (seekBar != null && fw6Var.d0 != nx6Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = ax6.k0;
                ax6 ax6Var = (ax6) dpVar;
                if (ax6Var.N != nx6Var && (sw6Var = (sw6) ax6Var.M.get(nx6Var.c)) != null) {
                    int i3 = sw6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sw6Var.u(z);
                    sw6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
