package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class rn7 extends da9 {
    public final int a;
    public final vn7 b;
    public final wn7 c;
    public final zn7 d;

    public rn7(zn7 zn7Var, int i, vn7 vn7Var, wn7 wn7Var) {
        this.d = zn7Var;
        this.a = i;
        this.b = vn7Var;
        this.c = wn7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            zn7 zn7Var = this.d;
            tn7[] tn7VarArr = zn7Var.X;
            int i2 = this.a;
            tn7VarArr[i2] = null;
            if (i2 != 2) {
                if (zn7Var.M && TextUtils.isEmpty(zn7Var.Q)) {
                    zn7Var.i0();
                }
            } else if (zn7Var.getParentActivity() != null) {
                gl.u1(zn7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zn7 zn7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            zn7Var.T0();
        }
        wn7 wn7Var = this.c;
        if (i2 >= 0) {
            vn7 vn7Var = this.b;
            if (vn7Var.f3.M0() >= vn7Var.g3.E.size() - 5 && !wn7Var.n) {
                zn7Var.B0(i3, false);
            }
        }
        if (i3 == 1) {
            zn7Var.C0(wn7Var);
        }
        zn7Var.S0(i3);
        zn7Var.F0(i3);
    }
}
