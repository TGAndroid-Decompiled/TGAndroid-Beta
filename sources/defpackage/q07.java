package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class q07 extends h27 {
    public final byte a;
    public final dq b;

    public q07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override
    public final void d(m27 m27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((t07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((p17) dqVar).e();
                return;
            case 3:
                ((a27) dqVar).n();
                return;
        }
    }

    @Override
    public final void e(m27 m27Var) {
        pd3 b;
        c27 c27Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((t07) dqVar).f();
                return;
            case 1:
                ((f17) dqVar).q(true);
                return;
            case 2:
                ((p17) dqVar).e();
                return;
            default:
                a27 a27Var = (a27) dqVar;
                if (m27Var == a27Var.r && m27.a() != null) {
                    l27 l27Var = m27Var.a;
                    o27.b();
                    for (m27 m27Var2 : DesugarCollections.unmodifiableList(l27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(a27Var.r.v).contains(m27Var2) && (b = a27Var.r.b(m27Var2)) != null && (c27Var = (c27) b.b) != null && c27Var.d && !a27Var.w.contains(m27Var2)) {
                            a27Var.o();
                            a27Var.l();
                            return;
                        }
                    }
                }
                a27Var.n();
                return;
        }
    }

    @Override
    public final void f(m27 m27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((t07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((p17) dqVar).e();
                return;
            case 3:
                ((a27) dqVar).n();
                return;
        }
    }

    @Override
    public final void g(m27 m27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((t07) dqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((p17) dqVar).dismiss();
                return;
            case 3:
                a27 a27Var = (a27) dqVar;
                a27Var.r = m27Var;
                a27Var.o();
                a27Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((f17) dqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((a27) dqVar).n();
                return;
        }
    }

    @Override
    public final void k(m27 m27Var) {
        s17 s17Var;
        boolean z;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                f17 f17Var = (f17) dqVar;
                SeekBar seekBar = (SeekBar) f17Var.i0.get(m27Var);
                int i = m27Var.p;
                short s = f17.G0;
                if (seekBar != null && f17Var.d0 != m27Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = a27.k0;
                a27 a27Var = (a27) dqVar;
                if (a27Var.N != m27Var && (s17Var = (s17) a27Var.M.get(m27Var.c)) != null) {
                    int i3 = s17Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s17Var.u(z);
                    s17Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
