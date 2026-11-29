package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class u8c extends ve4 {
    public final e9c Y;

    public u8c(e9c e9cVar, int i, t8c t8cVar) {
        super(5, i, t8cVar);
        this.Y = e9cVar;
    }

    @Override
    public final boolean A1() {
        e9c e9cVar = this.Y;
        if (e9cVar.n.getAdapter() == e9cVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return nd6.a0;
    }

    @Override
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int i2;
        View m;
        e9c e9cVar = this.Y;
        if (e9cVar.O) {
            return super.n0(i, vi2Var, ua9Var);
        }
        int i3 = 0;
        if (e9cVar.M != null) {
            return 0;
        }
        if (e9cVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                t8c t8cVar = e9cVar.n;
                View q = q(i3);
                t8cVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = e9cVar.r.m(i2)) != null && m.getTop() - i > hm.L(58.0f)) {
                i = m.getTop() - hm.L(58.0f);
            }
        }
        return super.n0(i, vi2Var, ua9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
