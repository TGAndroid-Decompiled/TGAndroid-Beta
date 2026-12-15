package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bgc extends rh4 {
    public final kgc Y;

    public bgc(kgc kgcVar, int i, agc agcVar) {
        super(5, i, agcVar);
        this.Y = kgcVar;
    }

    @Override
    public final boolean A1() {
        kgc kgcVar = this.Y;
        if (kgcVar.n.getAdapter() == kgcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return hi6.a0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int i2;
        View m;
        kgc kgcVar = this.Y;
        if (kgcVar.O) {
            return super.n0(i, yj2Var, bh9Var);
        }
        int i3 = 0;
        if (kgcVar.M != null) {
            return 0;
        }
        if (kgcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                agc agcVar = kgcVar.n;
                View q = q(i3);
                agcVar.getClass();
                int T = RecyclerView.T(q);
                if (T < 1) {
                    i2 = T;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = kgcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, bh9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
