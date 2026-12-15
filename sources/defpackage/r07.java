package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class r07 extends i27 {
    public final byte a;
    public final dq b;

    public r07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override
    public final void d(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((q17) dqVar).e();
                return;
            case 3:
                ((b27) dqVar).n();
                return;
        }
    }

    @Override
    public final void e(n27 n27Var) {
        pd3 b;
        d27 d27Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((u07) dqVar).f();
                return;
            case 1:
                ((g17) dqVar).q(true);
                return;
            case 2:
                ((q17) dqVar).e();
                return;
            default:
                b27 b27Var = (b27) dqVar;
                if (n27Var == b27Var.r && n27.a() != null) {
                    m27 m27Var = n27Var.a;
                    p27.b();
                    for (n27 n27Var2 : DesugarCollections.unmodifiableList(m27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(b27Var.r.v).contains(n27Var2) && (b = b27Var.r.b(n27Var2)) != null && (d27Var = (d27) b.b) != null && d27Var.d && !b27Var.w.contains(n27Var2)) {
                            b27Var.o();
                            b27Var.l();
                            return;
                        }
                    }
                }
                b27Var.n();
                return;
        }
    }

    @Override
    public final void f(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((q17) dqVar).e();
                return;
            case 3:
                ((b27) dqVar).n();
                return;
        }
    }

    @Override
    public final void g(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((q17) dqVar).dismiss();
                return;
            case 3:
                b27 b27Var = (b27) dqVar;
                b27Var.r = n27Var;
                b27Var.o();
                b27Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((g17) dqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((b27) dqVar).n();
                return;
        }
    }

    @Override
    public final void k(n27 n27Var) {
        t17 t17Var;
        boolean z;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                g17 g17Var = (g17) dqVar;
                SeekBar seekBar = (SeekBar) g17Var.i0.get(n27Var);
                int i = n27Var.p;
                short s = g17.G0;
                if (seekBar != null && g17Var.d0 != n27Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = b27.k0;
                b27 b27Var = (b27) dqVar;
                if (b27Var.N != n27Var && (t17Var = (t17) b27Var.M.get(n27Var.c)) != null) {
                    int i3 = t17Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t17Var.u(z);
                    t17Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
