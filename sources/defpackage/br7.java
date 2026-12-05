package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class br7 extends ke9 {
    public final int a;
    public final gr7 b;
    public final hr7 c;
    public final lr7 d;

    public br7(lr7 lr7Var, int i, gr7 gr7Var, hr7 hr7Var) {
        this.d = lr7Var;
        this.a = i;
        this.b = gr7Var;
        this.c = hr7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            lr7 lr7Var = this.d;
            dr7[] dr7VarArr = lr7Var.Y;
            int i2 = this.a;
            dr7VarArr[i2] = null;
            if (i2 != 2) {
                if (lr7Var.N && TextUtils.isEmpty(lr7Var.R)) {
                    lr7Var.v0();
                }
            } else if (lr7Var.getParentActivity() != null) {
                pl.v1(lr7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lr7 lr7Var = this.d;
        ok5 ok5Var = lr7Var.z0;
        if (ok5Var != null) {
            ok5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            lr7Var.Z1();
            lr7Var.P1(i3);
            lr7Var.W1(i3, true);
        }
        hr7 hr7Var = this.c;
        if (i2 >= 0) {
            gr7 gr7Var = this.b;
            if (gr7Var.f3.M0() >= gr7Var.g3.E.size() - 5 && !hr7Var.v) {
                lr7Var.n1(i3, false);
            }
        }
        if (i3 == 1) {
            lr7Var.o1(hr7Var);
        }
        if (lr7Var.U0()) {
            return;
        }
        lr7Var.R1(i3);
        lr7Var.Y1(i3);
        lr7Var.x1(i3);
        lr7Var.v1(i3);
    }
}
