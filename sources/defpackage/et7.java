package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class et7 extends vg9 {
    public final int a;
    public final it7 b;
    public final jt7 c;
    public final nt7 d;

    public et7(nt7 nt7Var, int i, it7 it7Var, jt7 jt7Var) {
        this.d = nt7Var;
        this.a = i;
        this.b = it7Var;
        this.c = jt7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            nt7 nt7Var = this.d;
            ft7[] ft7VarArr = nt7Var.Y;
            int i2 = this.a;
            ft7VarArr[i2] = null;
            if (i2 != 2) {
                if (nt7Var.N && TextUtils.isEmpty(nt7Var.R)) {
                    nt7Var.y0();
                }
            } else if (nt7Var.getParentActivity() != null) {
                bm.w1(nt7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nt7 nt7Var = this.d;
        vm5 vm5Var = nt7Var.z0;
        if (vm5Var != null) {
            vm5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            nt7Var.f2();
            nt7Var.W1(i3);
            nt7Var.c2(i3, true);
        }
        jt7 jt7Var = this.c;
        if (i2 >= 0) {
            it7 it7Var = this.b;
            if (it7Var.g3.M0() >= it7Var.h3.E.size() - 5 && !jt7Var.v) {
                nt7Var.t1(i3, false);
            }
        }
        if (i3 == 1) {
            nt7Var.v1(jt7Var);
        }
        if (nt7Var.Y0()) {
            return;
        }
        nt7Var.X1(i3);
        nt7Var.e2(i3);
        nt7Var.E1(i3);
        nt7Var.C1(i3);
    }
}
