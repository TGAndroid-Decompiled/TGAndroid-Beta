package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class vd2 extends tn9 {
    public final wd2 c;

    public vd2(wd2 wd2Var) {
        this.c = wd2Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.l3.R.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.l3.R.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        wd2 wd2Var = this.c;
        xd2 xd2Var = wd2Var.l3;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        if (i4 != 0) {
            boolean z = true;
            if (i4 != 1) {
                if (i4 == 2) {
                    m4c m4cVar = (m4c) view;
                    if (xd2Var.u0) {
                        i3 = 2131752370;
                    } else {
                        i3 = 2131743092;
                    }
                    m4cVar.setText(uo6.M0(i3, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) xd2Var.R.get(i - 1);
            uh1 uh1Var = (uh1) view;
            if (uh1Var.M) {
                xd2Var.S = null;
            }
            uh1Var.I = !xd2Var.u0;
            if (i >= xd2Var.R.size()) {
                z = false;
            }
            uh1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                xd2Var.S = uh1Var;
                return;
            }
            return;
        }
        tr5 tr5Var = (tr5) view;
        f8c.h(d7c.X5, wd2Var.r2, tr5Var);
        if (xd2Var.u0) {
            i2 = 2131752371;
        } else {
            i2 = 2131743093;
        }
        tr5Var.setText(uo6.M0(i2, null));
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        wd2 wd2Var = this.c;
        z6c z6cVar = wd2Var.r2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new vo9(new m4c(12, z6cVar, wd2Var.getContext()));
            }
            return new vo9(new qh1(this, wd2Var.getContext(), z6cVar));
        }
        return new vo9(new tr5(wd2Var.getContext(), z6cVar));
    }
}
