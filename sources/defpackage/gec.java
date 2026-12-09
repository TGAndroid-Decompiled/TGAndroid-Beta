package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gec extends dh4 {
    public final pec Y;

    public gec(pec pecVar, int i, fec fecVar) {
        super(5, i, fecVar);
        this.Y = pecVar;
    }

    @Override
    public final boolean A1() {
        pec pecVar = this.Y;
        if (pecVar.n.getAdapter() == pecVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return kh6.a0;
    }

    @Override
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        int i2;
        View m;
        pec pecVar = this.Y;
        if (pecVar.O) {
            return super.n0(i, mj2Var, fg9Var);
        }
        int i3 = 0;
        if (pecVar.M != null) {
            return 0;
        }
        if (pecVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                fec fecVar = pecVar.n;
                View q = q(i3);
                fecVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = pecVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, mj2Var, fg9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
