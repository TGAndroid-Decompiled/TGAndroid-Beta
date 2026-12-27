package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class p08 extends fp9 {
    public final int a;
    public final t08 b;
    public final u08 c;
    public final y08 d;

    public p08(y08 y08Var, int i, t08 t08Var, u08 u08Var) {
        this.d = y08Var;
        this.a = i;
        this.b = t08Var;
        this.c = u08Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            y08 y08Var = this.d;
            q08[] q08VarArr = y08Var.b0;
            int i2 = this.a;
            q08VarArr[i2] = null;
            if (i2 != 2) {
                if (y08Var.Q && TextUtils.isEmpty(y08Var.U)) {
                    y08Var.E0();
                }
            } else if (y08Var.getParentActivity() != null) {
                an.x1(y08Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y08 y08Var = this.d;
        ns5 ns5Var = y08Var.F0;
        if (ns5Var != null) {
            ns5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            y08Var.B1();
        }
        if (i3 != 2) {
            y08Var.m2();
            y08Var.d2(i3);
            y08Var.j2(i3, true);
        }
        u08 u08Var = this.c;
        if (i2 >= 0) {
            t08 t08Var = this.b;
            if (t08Var.i3.M0() >= t08Var.j3.H.size() - 5 && !u08Var.w) {
                y08Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            y08Var.z1(u08Var);
        }
        if (y08Var.c1()) {
            return;
        }
        y08Var.e2(i3);
        y08Var.l2(i3);
        y08Var.J1(i3);
        y08Var.H1(i3);
    }
}
