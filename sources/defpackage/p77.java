package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class p77 extends g97 {
    public final byte a;
    public final cr b;

    public p77(cr crVar, byte b) {
        this.a = b;
        this.b = crVar;
    }

    @Override
    public final void d(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((o87) crVar).e();
                return;
            case 3:
                ((z87) crVar).n();
                return;
        }
    }

    @Override
    public final void e(l97 l97Var) {
        bl3 b;
        b97 b97Var;
        byte b2 = this.a;
        cr crVar = this.b;
        switch (b2) {
            case 0:
                ((s77) crVar).f();
                return;
            case 1:
                ((e87) crVar).q(true);
                return;
            case 2:
                ((o87) crVar).e();
                return;
            default:
                z87 z87Var = (z87) crVar;
                if (l97Var == z87Var.r && l97.a() != null) {
                    k97 k97Var = l97Var.a;
                    n97.b();
                    for (l97 l97Var2 : DesugarCollections.unmodifiableList(k97Var.b)) {
                        if (!DesugarCollections.unmodifiableList(z87Var.r.v).contains(l97Var2) && (b = z87Var.r.b(l97Var2)) != null && (b97Var = (b97) b.b) != null && b97Var.d && !z87Var.w.contains(l97Var2)) {
                            z87Var.o();
                            z87Var.l();
                            return;
                        }
                    }
                }
                z87Var.n();
                return;
        }
    }

    @Override
    public final void f(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((o87) crVar).e();
                return;
            case 3:
                ((z87) crVar).n();
                return;
        }
    }

    @Override
    public final void g(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((o87) crVar).dismiss();
                return;
            case 3:
                z87 z87Var = (z87) crVar;
                z87Var.r = l97Var;
                z87Var.o();
                z87Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                ((e87) crVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((z87) crVar).n();
                return;
        }
    }

    @Override
    public final void k(l97 l97Var) {
        r87 r87Var;
        boolean z;
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                e87 e87Var = (e87) crVar;
                SeekBar seekBar = (SeekBar) e87Var.l0.get(l97Var);
                int i = l97Var.p;
                short s = e87.J0;
                if (seekBar != null && e87Var.g0 != l97Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = z87.n0;
                z87 z87Var = (z87) crVar;
                if (z87Var.Q != l97Var && (r87Var = (r87) z87Var.P.get(l97Var.c)) != null) {
                    int i3 = r87Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r87Var.u(z);
                    r87Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
