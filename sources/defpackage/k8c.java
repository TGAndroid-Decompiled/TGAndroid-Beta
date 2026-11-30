package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class k8c extends oe4 {
    public final t8c Y;

    public k8c(t8c t8cVar, int i, j8c j8cVar) {
        super(5, i, j8cVar);
        this.Y = t8cVar;
    }

    @Override
    public final boolean A1() {
        t8c t8cVar = this.Y;
        if (t8cVar.n.getAdapter() == t8cVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return sc6.a0;
    }

    @Override
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        int i2;
        View m;
        t8c t8cVar = this.Y;
        if (t8cVar.O) {
            return super.n0(i, wh2Var, ka9Var);
        }
        int i3 = 0;
        if (t8cVar.M != null) {
            return 0;
        }
        if (t8cVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                j8c j8cVar = t8cVar.n;
                View q = q(i3);
                j8cVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = t8cVar.r.m(i2)) != null && m.getTop() - i > gl.M(58.0f)) {
                i = m.getTop() - gl.M(58.0f);
            }
        }
        return super.n0(i, wh2Var, ka9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
