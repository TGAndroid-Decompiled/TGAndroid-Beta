package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class at7 extends rg9 {
    public final int a;
    public final et7 b;
    public final ft7 c;
    public final jt7 d;

    public at7(jt7 jt7Var, int i, et7 et7Var, ft7 ft7Var) {
        this.d = jt7Var;
        this.a = i;
        this.b = et7Var;
        this.c = ft7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            jt7 jt7Var = this.d;
            bt7[] bt7VarArr = jt7Var.Y;
            int i2 = this.a;
            bt7VarArr[i2] = null;
            if (i2 != 2) {
                if (jt7Var.N && TextUtils.isEmpty(jt7Var.R)) {
                    jt7Var.y0();
                }
            } else if (jt7Var.getParentActivity() != null) {
                bm.w1(jt7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jt7 jt7Var = this.d;
        sm5 sm5Var = jt7Var.z0;
        if (sm5Var != null) {
            sm5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            jt7Var.f2();
            jt7Var.W1(i3);
            jt7Var.c2(i3, true);
        }
        ft7 ft7Var = this.c;
        if (i2 >= 0) {
            et7 et7Var = this.b;
            if (et7Var.g3.M0() >= et7Var.h3.E.size() - 5 && !ft7Var.v) {
                jt7Var.t1(i3, false);
            }
        }
        if (i3 == 1) {
            jt7Var.v1(ft7Var);
        }
        if (jt7Var.Y0()) {
            return;
        }
        jt7Var.X1(i3);
        jt7Var.e2(i3);
        jt7Var.E1(i3);
        jt7Var.C1(i3);
    }
}
