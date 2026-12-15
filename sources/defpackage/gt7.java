package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class gt7 extends xg9 {
    public final int a;
    public final kt7 b;
    public final lt7 c;
    public final pt7 d;

    public gt7(pt7 pt7Var, int i, kt7 kt7Var, lt7 lt7Var) {
        this.d = pt7Var;
        this.a = i;
        this.b = kt7Var;
        this.c = lt7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            pt7 pt7Var = this.d;
            ht7[] ht7VarArr = pt7Var.Y;
            int i2 = this.a;
            ht7VarArr[i2] = null;
            if (i2 != 2) {
                if (pt7Var.N && TextUtils.isEmpty(pt7Var.R)) {
                    pt7Var.y0();
                }
            } else if (pt7Var.getParentActivity() != null) {
                bm.w1(pt7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pt7 pt7Var = this.d;
        xm5 xm5Var = pt7Var.z0;
        if (xm5Var != null) {
            xm5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            pt7Var.f2();
            pt7Var.W1(i3);
            pt7Var.c2(i3, true);
        }
        lt7 lt7Var = this.c;
        if (i2 >= 0) {
            kt7 kt7Var = this.b;
            if (kt7Var.g3.M0() >= kt7Var.h3.E.size() - 5 && !lt7Var.v) {
                pt7Var.t1(i3, false);
            }
        }
        if (i3 == 1) {
            pt7Var.v1(lt7Var);
        }
        if (pt7Var.Y0()) {
            return;
        }
        pt7Var.X1(i3);
        pt7Var.e2(i3);
        pt7Var.E1(i3);
        pt7Var.C1(i3);
    }
}
