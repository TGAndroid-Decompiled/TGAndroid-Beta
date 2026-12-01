package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tac extends pf4 {
    public final cbc Y;

    public tac(cbc cbcVar, int i, sac sacVar) {
        super(5, i, sacVar);
        this.Y = cbcVar;
    }

    @Override
    public final boolean A1() {
        cbc cbcVar = this.Y;
        if (cbcVar.n.getAdapter() == cbcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return ue6.a0;
    }

    @Override
    public final int n0(int i, qi2 qi2Var, sc9 sc9Var) {
        int i2;
        View m;
        cbc cbcVar = this.Y;
        if (cbcVar.O) {
            return super.n0(i, qi2Var, sc9Var);
        }
        int i3 = 0;
        if (cbcVar.M != null) {
            return 0;
        }
        if (cbcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                sac sacVar = cbcVar.n;
                View q = q(i3);
                sacVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = cbcVar.r.m(i2)) != null && m.getTop() - i > gl.M(58.0f)) {
                i = m.getTop() - gl.M(58.0f);
            }
        }
        return super.n0(i, qi2Var, sc9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
