package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class qs7 extends yf9 {
    public final int a;
    public final us7 b;
    public final vs7 c;
    public final zs7 d;

    public qs7(zs7 zs7Var, int i, us7 us7Var, vs7 vs7Var) {
        this.d = zs7Var;
        this.a = i;
        this.b = us7Var;
        this.c = vs7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            zs7 zs7Var = this.d;
            rs7[] rs7VarArr = zs7Var.Y;
            int i2 = this.a;
            rs7VarArr[i2] = null;
            if (i2 != 2) {
                if (zs7Var.N && TextUtils.isEmpty(zs7Var.R)) {
                    zs7Var.x0();
                }
            } else if (zs7Var.getParentActivity() != null) {
                bm.w1(zs7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zs7 zs7Var = this.d;
        yl5 yl5Var = zs7Var.z0;
        if (yl5Var != null) {
            yl5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            zs7Var.e2();
            zs7Var.V1(i3);
            zs7Var.b2(i3, true);
        }
        vs7 vs7Var = this.c;
        if (i2 >= 0) {
            us7 us7Var = this.b;
            if (us7Var.g3.M0() >= us7Var.h3.E.size() - 5 && !vs7Var.v) {
                zs7Var.s1(i3, false);
            }
        }
        if (i3 == 1) {
            zs7Var.u1(vs7Var);
        }
        if (zs7Var.X0()) {
            return;
        }
        zs7Var.W1(i3);
        zs7Var.d2(i3);
        zs7Var.D1(i3);
        zs7Var.B1(i3);
    }
}
