package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class eae extends em4 {
    public final nae Y;

    public eae(nae naeVar, int i, dae daeVar) {
        super(5, i, daeVar);
        this.Y = naeVar;
    }

    @Override
    public final boolean A1() {
        nae naeVar = this.Y;
        if (naeVar.n.getAdapter() == naeVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return qo6.a0;
    }

    @Override
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int i2;
        View m;
        nae naeVar = this.Y;
        if (naeVar.R) {
            return super.n0(i, vl2Var, mp9Var);
        }
        int i3 = 0;
        if (naeVar.P != null) {
            return 0;
        }
        if (naeVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                dae daeVar = naeVar.n;
                View q = q(i3);
                daeVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = naeVar.r.m(i2)) != null && m.getTop() - i > an.M(58.0f)) {
                i = m.getTop() - an.M(58.0f);
            }
        }
        return super.n0(i, vl2Var, mp9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
