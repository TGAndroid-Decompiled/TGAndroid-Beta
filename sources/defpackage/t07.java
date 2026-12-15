package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class t07 extends k27 {
    public final byte a;
    public final dq b;

    public t07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override
    public final void d(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s17) dqVar).e();
                return;
            case 3:
                ((d27) dqVar).n();
                return;
        }
    }

    @Override
    public final void e(p27 p27Var) {
        pd3 b;
        f27 f27Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((w07) dqVar).f();
                return;
            case 1:
                ((i17) dqVar).q(true);
                return;
            case 2:
                ((s17) dqVar).e();
                return;
            default:
                d27 d27Var = (d27) dqVar;
                if (p27Var == d27Var.r && p27.a() != null) {
                    o27 o27Var = p27Var.a;
                    r27.b();
                    for (p27 p27Var2 : DesugarCollections.unmodifiableList(o27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(d27Var.r.v).contains(p27Var2) && (b = d27Var.r.b(p27Var2)) != null && (f27Var = (f27) b.b) != null && f27Var.d && !d27Var.w.contains(p27Var2)) {
                            d27Var.o();
                            d27Var.l();
                            return;
                        }
                    }
                }
                d27Var.n();
                return;
        }
    }

    @Override
    public final void f(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s17) dqVar).e();
                return;
            case 3:
                ((d27) dqVar).n();
                return;
        }
    }

    @Override
    public final void g(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s17) dqVar).dismiss();
                return;
            case 3:
                d27 d27Var = (d27) dqVar;
                d27Var.r = p27Var;
                d27Var.o();
                d27Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((i17) dqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((d27) dqVar).n();
                return;
        }
    }

    @Override
    public final void k(p27 p27Var) {
        v17 v17Var;
        boolean z;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                i17 i17Var = (i17) dqVar;
                SeekBar seekBar = (SeekBar) i17Var.i0.get(p27Var);
                int i = p27Var.p;
                short s = i17.G0;
                if (seekBar != null && i17Var.d0 != p27Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = d27.k0;
                d27 d27Var = (d27) dqVar;
                if (d27Var.N != p27Var && (v17Var = (v17) d27Var.M.get(p27Var.c)) != null) {
                    int i3 = v17Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v17Var.u(z);
                    v17Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
