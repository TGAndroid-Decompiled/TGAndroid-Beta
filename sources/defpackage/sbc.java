package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sbc extends lg4 {
    public final bcc Y;

    public sbc(bcc bccVar, int i, rbc rbcVar) {
        super(5, i, rbcVar);
        this.Y = bccVar;
    }

    @Override
    public final boolean A1() {
        bcc bccVar = this.Y;
        if (bccVar.n.getAdapter() == bccVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return pf6.a0;
    }

    @Override
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
        int i2;
        View m;
        bcc bccVar = this.Y;
        if (bccVar.O) {
            return super.n0(i, dj2Var, md9Var);
        }
        int i3 = 0;
        if (bccVar.M != null) {
            return 0;
        }
        if (bccVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                rbc rbcVar = bccVar.n;
                View q = q(i3);
                rbcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = bccVar.r.m(i2)) != null && m.getTop() - i > ol.M(58.0f)) {
                i = m.getTop() - ol.M(58.0f);
            }
        }
        return super.n0(i, dj2Var, md9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
