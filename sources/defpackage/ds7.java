package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class ds7 extends pf9 {
    public final int a;
    public final hs7 b;
    public final is7 c;
    public final ms7 d;

    public ds7(ms7 ms7Var, int i, hs7 hs7Var, is7 is7Var) {
        this.d = ms7Var;
        this.a = i;
        this.b = hs7Var;
        this.c = is7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ms7 ms7Var = this.d;
            es7[] es7VarArr = ms7Var.Y;
            int i2 = this.a;
            es7VarArr[i2] = null;
            if (i2 != 2) {
                if (ms7Var.N && TextUtils.isEmpty(ms7Var.R)) {
                    ms7Var.y0();
                }
            } else if (ms7Var.getParentActivity() != null) {
                am.w1(ms7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ms7 ms7Var = this.d;
        xl5 xl5Var = ms7Var.z0;
        if (xl5Var != null) {
            xl5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            ms7Var.g2();
            ms7Var.X1(i3);
            ms7Var.d2(i3, true);
        }
        is7 is7Var = this.c;
        if (i2 >= 0) {
            hs7 hs7Var = this.b;
            if (hs7Var.g3.M0() >= hs7Var.h3.E.size() - 5 && !is7Var.v) {
                ms7Var.u1(i3, false);
            }
        }
        if (i3 == 1) {
            ms7Var.w1(is7Var);
        }
        if (ms7Var.Y0()) {
            return;
        }
        ms7Var.Y1(i3);
        ms7Var.f2(i3);
        ms7Var.F1(i3);
        ms7Var.D1(i3);
    }
}
