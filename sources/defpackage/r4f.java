package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class r4f extends mi4 {
    public final y4f Y;

    public r4f(y4f y4fVar, int i, qx qxVar) {
        super(5, i, qxVar);
        this.Y = y4fVar;
    }

    @Override
    public final boolean A1() {
        y4f y4fVar = this.Y;
        if (y4fVar.n.getAdapter() == y4fVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return fj6.a0;
    }

    @Override
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        int i2;
        View m;
        y4f y4fVar = this.Y;
        if (y4fVar.R) {
            return super.n0(i, jj2Var, zh9Var);
        }
        int i3 = 0;
        if (y4fVar.P != null) {
            return 0;
        }
        if (y4fVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qx qxVar = y4fVar.n;
                View q = q(i3);
                qxVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = y4fVar.r.m(i2)) != null && m.getTop() - i > nm.M(58.0f)) {
                i = m.getTop() - nm.M(58.0f);
            }
        }
        return super.n0(i, jj2Var, zh9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
