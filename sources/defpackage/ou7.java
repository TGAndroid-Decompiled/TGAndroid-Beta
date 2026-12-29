package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class ou7 extends sh9 {
    public final int a;
    public final su7 b;
    public final tu7 c;
    public final xu7 d;

    public ou7(xu7 xu7Var, int i, su7 su7Var, tu7 tu7Var) {
        this.d = xu7Var;
        this.a = i;
        this.b = su7Var;
        this.c = tu7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            xu7 xu7Var = this.d;
            pu7[] pu7VarArr = xu7Var.b0;
            int i2 = this.a;
            pu7VarArr[i2] = null;
            if (i2 != 2) {
                if (xu7Var.Q && TextUtils.isEmpty(xu7Var.U)) {
                    xu7Var.E0();
                }
            } else if (xu7Var.getParentActivity() != null) {
                nm.x1(xu7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xu7 xu7Var = this.d;
        an5 an5Var = xu7Var.F0;
        if (an5Var != null) {
            an5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            xu7Var.B1();
        }
        if (i3 != 2) {
            xu7Var.m2();
            xu7Var.d2(i3);
            xu7Var.j2(i3, true);
        }
        tu7 tu7Var = this.c;
        if (i2 >= 0) {
            su7 su7Var = this.b;
            if (su7Var.i3.M0() >= su7Var.j3.H.size() - 5 && !tu7Var.w) {
                xu7Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            xu7Var.z1(tu7Var);
        }
        if (xu7Var.c1()) {
            return;
        }
        xu7Var.e2(i3);
        xu7Var.l2(i3);
        xu7Var.J1(i3);
        xu7Var.H1(i3);
    }
}
