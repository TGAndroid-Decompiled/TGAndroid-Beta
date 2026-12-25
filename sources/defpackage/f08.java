package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class f08 extends lo9 {
    public final int a;
    public final j08 b;
    public final k08 c;
    public final o08 d;

    public f08(o08 o08Var, int i, j08 j08Var, k08 k08Var) {
        this.d = o08Var;
        this.a = i;
        this.b = j08Var;
        this.c = k08Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            o08 o08Var = this.d;
            g08[] g08VarArr = o08Var.b0;
            int i2 = this.a;
            g08VarArr[i2] = null;
            if (i2 != 2) {
                if (o08Var.Q && TextUtils.isEmpty(o08Var.U)) {
                    o08Var.E0();
                }
            } else if (o08Var.getParentActivity() != null) {
                cn.x1(o08Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o08 o08Var = this.d;
        ss5 ss5Var = o08Var.E0;
        if (ss5Var != null) {
            ss5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            o08Var.B1();
        }
        if (i3 != 2) {
            o08Var.m2();
            o08Var.d2(i3);
            o08Var.j2(i3, true);
        }
        k08 k08Var = this.c;
        if (i2 >= 0) {
            j08 j08Var = this.b;
            if (j08Var.i3.M0() >= j08Var.j3.H.size() - 5 && !k08Var.w) {
                o08Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            o08Var.z1(k08Var);
        }
        if (o08Var.c1()) {
            return;
        }
        o08Var.e2(i3);
        o08Var.l2(i3);
        o08Var.J1(i3);
        o08Var.H1(i3);
    }
}
