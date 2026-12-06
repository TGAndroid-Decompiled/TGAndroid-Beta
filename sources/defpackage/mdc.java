package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mdc extends zg4 {
    public final vdc Y;

    public mdc(vdc vdcVar, int i, ldc ldcVar) {
        super(5, i, ldcVar);
        this.Y = vdcVar;
    }

    @Override
    public final boolean A1() {
        vdc vdcVar = this.Y;
        if (vdcVar.n.getAdapter() == vdcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return fg6.a0;
    }

    @Override
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        int i2;
        View m;
        vdc vdcVar = this.Y;
        if (vdcVar.O) {
            return super.n0(i, ij2Var, bf9Var);
        }
        int i3 = 0;
        if (vdcVar.M != null) {
            return 0;
        }
        if (vdcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                ldc ldcVar = vdcVar.n;
                View q = q(i3);
                ldcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = vdcVar.r.m(i2)) != null && m.getTop() - i > ul.M(58.0f)) {
                i = m.getTop() - ul.M(58.0f);
            }
        }
        return super.n0(i, ij2Var, bf9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
