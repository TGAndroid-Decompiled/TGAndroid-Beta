package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class rpc extends jm4 {
    public final aqc Y;

    public rpc(aqc aqcVar, int i, qpc qpcVar) {
        super(5, i, qpcVar);
        this.Y = aqcVar;
    }

    @Override
    public final boolean A1() {
        aqc aqcVar = this.Y;
        if (aqcVar.n.getAdapter() == aqcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return uo6.a0;
    }

    @Override
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int i2;
        View m;
        aqc aqcVar = this.Y;
        if (aqcVar.R) {
            return super.n0(i, cm2Var, so9Var);
        }
        int i3 = 0;
        if (aqcVar.P != null) {
            return 0;
        }
        if (aqcVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qpc qpcVar = aqcVar.n;
                View q = q(i3);
                qpcVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = aqcVar.r.m(i2)) != null && m.getTop() - i > cn.M(58.0f)) {
                i = m.getTop() - cn.M(58.0f);
            }
        }
        return super.n0(i, cm2Var, so9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
