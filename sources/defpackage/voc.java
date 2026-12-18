package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class voc extends hl4 {
    public final epc Y;

    public voc(epc epcVar, int i, uoc uocVar) {
        super(5, i, uocVar);
        this.Y = epcVar;
    }

    @Override
    public final boolean A1() {
        epc epcVar = this.Y;
        if (epcVar.n.getAdapter() == epcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return on6.a0;
    }

    @Override
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        int i2;
        View m;
        epc epcVar = this.Y;
        if (epcVar.R) {
            return super.n0(i, bl2Var, zn9Var);
        }
        int i3 = 0;
        if (epcVar.P != null) {
            return 0;
        }
        if (epcVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                uoc uocVar = epcVar.n;
                View q = q(i3);
                uocVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = epcVar.r.m(i2)) != null && m.getTop() - i > cm.M(58.0f)) {
                i = m.getTop() - cm.M(58.0f);
            }
        }
        return super.n0(i, bl2Var, zn9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
