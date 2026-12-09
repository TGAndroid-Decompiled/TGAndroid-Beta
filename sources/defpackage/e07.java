package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class e07 extends w17 {
    public final byte a;
    public final cq b;

    public e07(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override
    public final void d(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((e17) cqVar).e();
                return;
            case 3:
                ((p17) cqVar).n();
                return;
        }
    }

    @Override
    public final void e(b27 b27Var) {
        tm4 b;
        r17 r17Var;
        byte b2 = this.a;
        cq cqVar = this.b;
        switch (b2) {
            case 0:
                ((h07) cqVar).f();
                return;
            case 1:
                ((u07) cqVar).q(true);
                return;
            case 2:
                ((e17) cqVar).e();
                return;
            default:
                p17 p17Var = (p17) cqVar;
                if (b27Var == p17Var.r && b27.a() != null) {
                    a27 a27Var = b27Var.a;
                    d27.b();
                    for (b27 b27Var2 : DesugarCollections.unmodifiableList(a27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(p17Var.r.v).contains(b27Var2) && (b = p17Var.r.b(b27Var2)) != null && (r17Var = (r17) b.b) != null && r17Var.d && !p17Var.w.contains(b27Var2)) {
                            p17Var.o();
                            p17Var.l();
                            return;
                        }
                    }
                }
                p17Var.n();
                return;
        }
    }

    @Override
    public final void f(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((e17) cqVar).e();
                return;
            case 3:
                ((p17) cqVar).n();
                return;
        }
    }

    @Override
    public final void g(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((e17) cqVar).dismiss();
                return;
            case 3:
                p17 p17Var = (p17) cqVar;
                p17Var.r = b27Var;
                p17Var.o();
                p17Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                ((u07) cqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((p17) cqVar).n();
                return;
        }
    }

    @Override
    public final void k(b27 b27Var) {
        h17 h17Var;
        boolean z;
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                u07 u07Var = (u07) cqVar;
                SeekBar seekBar = (SeekBar) u07Var.i0.get(b27Var);
                int i = b27Var.p;
                short s = u07.G0;
                if (seekBar != null && u07Var.d0 != b27Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = p17.k0;
                p17 p17Var = (p17) cqVar;
                if (p17Var.N != b27Var && (h17Var = (h17) p17Var.M.get(b27Var.c)) != null) {
                    int i3 = h17Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h17Var.u(z);
                    h17Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
