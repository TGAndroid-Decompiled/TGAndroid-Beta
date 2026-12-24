package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class uic extends ph4 {
    public final djc Y;

    public uic(djc djcVar, int i, tic ticVar) {
        super(5, i, ticVar);
        this.Y = djcVar;
    }

    @Override
    public final boolean A1() {
        djc djcVar = this.Y;
        if (djcVar.n.getAdapter() == djcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return wi6.a0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        int i2;
        View m;
        djc djcVar = this.Y;
        if (djcVar.O) {
            return super.n0(i, yj2Var, zi9Var);
        }
        int i3 = 0;
        if (djcVar.M != null) {
            return 0;
        }
        if (djcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                tic ticVar = djcVar.n;
                View q = q(i3);
                ticVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = djcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, zi9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
