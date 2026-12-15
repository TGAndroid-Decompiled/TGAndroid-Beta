package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class n07 extends e27 {
    public final byte a;
    public final dq b;

    public n07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override
    public final void d(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((m17) dqVar).e();
                return;
            case 3:
                ((x17) dqVar).n();
                return;
        }
    }

    @Override
    public final void e(j27 j27Var) {
        pd3 b;
        z17 z17Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((q07) dqVar).f();
                return;
            case 1:
                ((c17) dqVar).q(true);
                return;
            case 2:
                ((m17) dqVar).e();
                return;
            default:
                x17 x17Var = (x17) dqVar;
                if (j27Var == x17Var.r && j27.a() != null) {
                    i27 i27Var = j27Var.a;
                    l27.b();
                    for (j27 j27Var2 : DesugarCollections.unmodifiableList(i27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(x17Var.r.v).contains(j27Var2) && (b = x17Var.r.b(j27Var2)) != null && (z17Var = (z17) b.b) != null && z17Var.d && !x17Var.w.contains(j27Var2)) {
                            x17Var.o();
                            x17Var.l();
                            return;
                        }
                    }
                }
                x17Var.n();
                return;
        }
    }

    @Override
    public final void f(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((m17) dqVar).e();
                return;
            case 3:
                ((x17) dqVar).n();
                return;
        }
    }

    @Override
    public final void g(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((m17) dqVar).dismiss();
                return;
            case 3:
                x17 x17Var = (x17) dqVar;
                x17Var.r = j27Var;
                x17Var.o();
                x17Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((c17) dqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((x17) dqVar).n();
                return;
        }
    }

    @Override
    public final void k(j27 j27Var) {
        p17 p17Var;
        boolean z;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                c17 c17Var = (c17) dqVar;
                SeekBar seekBar = (SeekBar) c17Var.i0.get(j27Var);
                int i = j27Var.p;
                short s = c17.G0;
                if (seekBar != null && c17Var.d0 != j27Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = x17.k0;
                x17 x17Var = (x17) dqVar;
                if (x17Var.N != j27Var && (p17Var = (p17) x17Var.M.get(j27Var.c)) != null) {
                    int i3 = p17Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p17Var.u(z);
                    p17Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
