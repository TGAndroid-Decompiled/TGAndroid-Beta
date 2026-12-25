package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class np4 extends tn9 {
    public final vp4 c;

    public np4(vp4 vp4Var) {
        this.c = vp4Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        vp4 vp4Var = this.c;
        ArrayList arrayList = vp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vp4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        if (vo9Var.f == 0) {
            am3 am3Var = (am3) vo9Var.a;
            vp4 vp4Var = this.c;
            qh7 qh7Var = (qh7) vp4Var.f.get(i);
            am3Var.R = vp4Var.t0;
            am3Var.b0(qh7.E0(qh7Var.k), qh7Var, qh7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            am3Var.v2 = z;
            if (am3Var.getMessage() != null && am3Var.getMessage().i1() == qh7Var.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            am3Var.getViewTreeObserver().addOnPreDrawListener(new c72(this, am3Var, qh7Var, z2, (byte) 1));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        wr3 wr3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new rh5(viewGroup.getContext(), null);
                r2.setText(uo6.M0(2131745318, null));
                return jz6.h(r2, r2, -1, -2);
            }
            ?? nt4Var = new nt4(viewGroup.getContext(), null);
            nt4Var.setIsSingleCell(true);
            nt4Var.setViewType(1);
            wr3Var = nt4Var;
        } else {
            wr3Var = new wr3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = wr3Var;
        return jz6.h(r2, r2, -1, -2);
    }
}
