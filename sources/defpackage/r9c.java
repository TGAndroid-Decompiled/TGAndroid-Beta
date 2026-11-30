package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class r9c extends ue4 {
    public final aac Y;

    public r9c(aac aacVar, int i, q9c q9cVar) {
        super(5, i, q9cVar);
        this.Y = aacVar;
    }

    @Override
    public final boolean A1() {
        aac aacVar = this.Y;
        if (aacVar.n.getAdapter() == aacVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return xd6.a0;
    }

    @Override
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        int i2;
        View m;
        aac aacVar = this.Y;
        if (aacVar.O) {
            return super.n0(i, xh2Var, rb9Var);
        }
        int i3 = 0;
        if (aacVar.M != null) {
            return 0;
        }
        if (aacVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                q9c q9cVar = aacVar.n;
                View q = q(i3);
                q9cVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = aacVar.r.m(i2)) != null && m.getTop() - i > hl.M(58.0f)) {
                i = m.getTop() - hl.M(58.0f);
            }
        }
        return super.n0(i, xh2Var, rb9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
