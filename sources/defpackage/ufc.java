package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ufc extends ph4 {
    public final dgc Y;

    public ufc(dgc dgcVar, int i, tfc tfcVar) {
        super(5, i, tfcVar);
        this.Y = dgcVar;
    }

    @Override
    public final boolean A1() {
        dgc dgcVar = this.Y;
        if (dgcVar.n.getAdapter() == dgcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return fi6.a0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        int i2;
        View m;
        dgc dgcVar = this.Y;
        if (dgcVar.O) {
            return super.n0(i, yj2Var, yg9Var);
        }
        int i3 = 0;
        if (dgcVar.M != null) {
            return 0;
        }
        if (dgcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                tfc tfcVar = dgcVar.n;
                View q = q(i3);
                tfcVar.getClass();
                int T = RecyclerView.T(q);
                if (T < 1) {
                    i2 = T;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = dgcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, yg9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
