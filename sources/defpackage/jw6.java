package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class jw6 extends by6 {
    public final byte a;
    public final dq b;

    public jw6(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override
    public final void d(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((jx6) dqVar).e();
                return;
            case 3:
                ((ux6) dqVar).n();
                return;
        }
    }

    @Override
    public final void e(gy6 gy6Var) {
        ci4 b;
        wx6 wx6Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((mw6) dqVar).f();
                return;
            case 1:
                ((zw6) dqVar).q(true);
                return;
            case 2:
                ((jx6) dqVar).e();
                return;
            default:
                ux6 ux6Var = (ux6) dqVar;
                if (gy6Var == ux6Var.r && gy6.a() != null) {
                    fy6 fy6Var = gy6Var.a;
                    iy6.b();
                    for (gy6 gy6Var2 : DesugarCollections.unmodifiableList(fy6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(ux6Var.r.v).contains(gy6Var2) && (b = ux6Var.r.b(gy6Var2)) != null && (wx6Var = (wx6) b.b) != null && wx6Var.d && !ux6Var.w.contains(gy6Var2)) {
                            ux6Var.o();
                            ux6Var.l();
                            return;
                        }
                    }
                }
                ux6Var.n();
                return;
        }
    }

    @Override
    public final void f(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((jx6) dqVar).e();
                return;
            case 3:
                ((ux6) dqVar).n();
                return;
        }
    }

    @Override
    public final void g(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((jx6) dqVar).dismiss();
                return;
            case 3:
                ux6 ux6Var = (ux6) dqVar;
                ux6Var.r = gy6Var;
                ux6Var.o();
                ux6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((zw6) dqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((ux6) dqVar).n();
                return;
        }
    }

    @Override
    public final void k(gy6 gy6Var) {
        mx6 mx6Var;
        boolean z;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                zw6 zw6Var = (zw6) dqVar;
                SeekBar seekBar = (SeekBar) zw6Var.i0.get(gy6Var);
                int i = gy6Var.p;
                short s = zw6.G0;
                if (seekBar != null && zw6Var.d0 != gy6Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = ux6.k0;
                ux6 ux6Var = (ux6) dqVar;
                if (ux6Var.N != gy6Var && (mx6Var = (mx6) ux6Var.M.get(gy6Var.c)) != null) {
                    int i3 = mx6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mx6Var.u(z);
                    mx6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
