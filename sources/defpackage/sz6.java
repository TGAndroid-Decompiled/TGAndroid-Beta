package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class sz6 extends k17 {
    public final byte a;
    public final cq b;

    public sz6(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override
    public final void d(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s07) cqVar).e();
                return;
            case 3:
                ((d17) cqVar).n();
                return;
        }
    }

    @Override
    public final void e(p17 p17Var) {
        w64 b;
        f17 f17Var;
        byte b2 = this.a;
        cq cqVar = this.b;
        switch (b2) {
            case 0:
                ((vz6) cqVar).f();
                return;
            case 1:
                ((i07) cqVar).q(true);
                return;
            case 2:
                ((s07) cqVar).e();
                return;
            default:
                d17 d17Var = (d17) cqVar;
                if (p17Var == d17Var.r && p17.a() != null) {
                    o17 o17Var = p17Var.a;
                    r17.b();
                    for (p17 p17Var2 : DesugarCollections.unmodifiableList(o17Var.b)) {
                        if (!DesugarCollections.unmodifiableList(d17Var.r.v).contains(p17Var2) && (b = d17Var.r.b(p17Var2)) != null && (f17Var = (f17) b.b) != null && f17Var.d && !d17Var.w.contains(p17Var2)) {
                            d17Var.o();
                            d17Var.l();
                            return;
                        }
                    }
                }
                d17Var.n();
                return;
        }
    }

    @Override
    public final void f(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s07) cqVar).e();
                return;
            case 3:
                ((d17) cqVar).n();
                return;
        }
    }

    @Override
    public final void g(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((s07) cqVar).dismiss();
                return;
            case 3:
                d17 d17Var = (d17) cqVar;
                d17Var.r = p17Var;
                d17Var.o();
                d17Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                ((i07) cqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((d17) cqVar).n();
                return;
        }
    }

    @Override
    public final void k(p17 p17Var) {
        v07 v07Var;
        boolean z;
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                i07 i07Var = (i07) cqVar;
                SeekBar seekBar = (SeekBar) i07Var.i0.get(p17Var);
                int i = p17Var.p;
                short s = i07.G0;
                if (seekBar != null && i07Var.d0 != p17Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = d17.k0;
                d17 d17Var = (d17) cqVar;
                if (d17Var.N != p17Var && (v07Var = (v07) d17Var.M.get(p17Var.c)) != null) {
                    int i3 = v07Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v07Var.u(z);
                    v07Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
