package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class rbc extends kg4 {
    public final acc Y;

    public rbc(acc accVar, int i, qbc qbcVar) {
        super(5, i, qbcVar);
        this.Y = accVar;
    }

    @Override
    public final boolean A1() {
        acc accVar = this.Y;
        if (accVar.n.getAdapter() == accVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return of6.a0;
    }

    @Override
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int i2;
        View m;
        acc accVar = this.Y;
        if (accVar.O) {
            return super.n0(i, dj2Var, ld9Var);
        }
        int i3 = 0;
        if (accVar.M != null) {
            return 0;
        }
        if (accVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qbc qbcVar = accVar.n;
                View q = q(i3);
                qbcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = accVar.r.m(i2)) != null && m.getTop() - i > ol.M(58.0f)) {
                i = m.getTop() - ol.M(58.0f);
            }
        }
        return super.n0(i, dj2Var, ld9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
