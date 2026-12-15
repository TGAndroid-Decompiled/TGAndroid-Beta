package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fgc extends sh4 {
    public final ogc Y;

    public fgc(ogc ogcVar, int i, egc egcVar) {
        super(5, i, egcVar);
        this.Y = ogcVar;
    }

    @Override
    public final boolean A1() {
        ogc ogcVar = this.Y;
        if (ogcVar.n.getAdapter() == ogcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return ki6.a0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
        int i2;
        View m;
        ogc ogcVar = this.Y;
        if (ogcVar.O) {
            return super.n0(i, yj2Var, eh9Var);
        }
        int i3 = 0;
        if (ogcVar.M != null) {
            return 0;
        }
        if (ogcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                egc egcVar = ogcVar.n;
                View q = q(i3);
                egcVar.getClass();
                int T = RecyclerView.T(q);
                if (T < 1) {
                    i2 = T;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = ogcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, eh9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
