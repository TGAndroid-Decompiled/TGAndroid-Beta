package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class px6 extends hz6 {
    public final byte a;
    public final cp b;

    public px6(cp cpVar, byte b) {
        this.a = b;
        this.b = cpVar;
    }

    @Override
    public final void d(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((oy6) cpVar).e();
                return;
            case 3:
                ((zy6) cpVar).n();
                return;
        }
    }

    @Override
    public final void e(mz6 mz6Var) {
        sq3 b;
        bz6 bz6Var;
        byte b2 = this.a;
        cp cpVar = this.b;
        switch (b2) {
            case 0:
                ((sx6) cpVar).f();
                return;
            case 1:
                ((ey6) cpVar).q(true);
                return;
            case 2:
                ((oy6) cpVar).e();
                return;
            default:
                zy6 zy6Var = (zy6) cpVar;
                if (mz6Var == zy6Var.r && mz6.a() != null) {
                    lz6 lz6Var = mz6Var.a;
                    oz6.b();
                    for (mz6 mz6Var2 : DesugarCollections.unmodifiableList(lz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(zy6Var.r.v).contains(mz6Var2) && (b = zy6Var.r.b(mz6Var2)) != null && (bz6Var = (bz6) b.a) != null && bz6Var.d && !zy6Var.w.contains(mz6Var2)) {
                            zy6Var.o();
                            zy6Var.l();
                            return;
                        }
                    }
                }
                zy6Var.n();
                return;
        }
    }

    @Override
    public final void f(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((oy6) cpVar).e();
                return;
            case 3:
                ((zy6) cpVar).n();
                return;
        }
    }

    @Override
    public final void g(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((oy6) cpVar).dismiss();
                return;
            case 3:
                zy6 zy6Var = (zy6) cpVar;
                zy6Var.r = mz6Var;
                zy6Var.o();
                zy6Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ((ey6) cpVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((zy6) cpVar).n();
                return;
        }
    }

    @Override
    public final void k(mz6 mz6Var) {
        ry6 ry6Var;
        boolean z;
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ey6 ey6Var = (ey6) cpVar;
                SeekBar seekBar = (SeekBar) ey6Var.i0.get(mz6Var);
                int i = mz6Var.p;
                short s = ey6.G0;
                if (seekBar != null && ey6Var.d0 != mz6Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = zy6.k0;
                zy6 zy6Var = (zy6) cpVar;
                if (zy6Var.N != mz6Var && (ry6Var = (ry6) zy6Var.M.get(mz6Var.c)) != null) {
                    int i3 = ry6Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ry6Var.u(z);
                    ry6Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
