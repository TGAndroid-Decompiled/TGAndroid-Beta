package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bec extends ch4 {
    public final kec Y;

    public bec(kec kecVar, int i, aec aecVar) {
        super(5, i, aecVar);
        this.Y = kecVar;
    }

    @Override
    public final boolean A1() {
        kec kecVar = this.Y;
        if (kecVar.n.getAdapter() == kecVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return jh6.a0;
    }

    @Override
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        int i2;
        View m;
        kec kecVar = this.Y;
        if (kecVar.O) {
            return super.n0(i, mj2Var, wf9Var);
        }
        int i3 = 0;
        if (kecVar.M != null) {
            return 0;
        }
        if (kecVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                aec aecVar = kecVar.n;
                View q = q(i3);
                aecVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = kecVar.r.m(i2)) != null && m.getTop() - i > am.M(58.0f)) {
                i = m.getTop() - am.M(58.0f);
            }
        }
        return super.n0(i, mj2Var, wf9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
