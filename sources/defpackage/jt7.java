package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class jt7 extends ag9 {
    public final int a;
    public final nt7 b;
    public final ot7 c;
    public final st7 d;

    public jt7(st7 st7Var, int i, nt7 nt7Var, ot7 ot7Var) {
        this.d = st7Var;
        this.a = i;
        this.b = nt7Var;
        this.c = ot7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            st7 st7Var = this.d;
            kt7[] kt7VarArr = st7Var.b0;
            int i2 = this.a;
            kt7VarArr[i2] = null;
            if (i2 != 2) {
                if (st7Var.Q && TextUtils.isEmpty(st7Var.U)) {
                    st7Var.E0();
                }
            } else if (st7Var.getParentActivity() != null) {
                nm.x1(st7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        st7 st7Var = this.d;
        ym5 ym5Var = st7Var.F0;
        if (ym5Var != null) {
            ym5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            st7Var.B1();
        }
        if (i3 != 2) {
            st7Var.m2();
            st7Var.d2(i3);
            st7Var.j2(i3, true);
        }
        ot7 ot7Var = this.c;
        if (i2 >= 0) {
            nt7 nt7Var = this.b;
            if (nt7Var.i3.M0() >= nt7Var.j3.H.size() - 5 && !ot7Var.w) {
                st7Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            st7Var.z1(ot7Var);
        }
        if (st7Var.c1()) {
            return;
        }
        st7Var.e2(i3);
        st7Var.l2(i3);
        st7Var.J1(i3);
        st7Var.H1(i3);
    }
}
