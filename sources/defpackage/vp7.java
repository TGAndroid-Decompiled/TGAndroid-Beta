package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class vp7 extends lc9 {
    public final int a;
    public final zp7 b;
    public final aq7 c;
    public final dq7 d;

    public vp7(dq7 dq7Var, int i, zp7 zp7Var, aq7 aq7Var) {
        this.d = dq7Var;
        this.a = i;
        this.b = zp7Var;
        this.c = aq7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            dq7 dq7Var = this.d;
            xp7[] xp7VarArr = dq7Var.X;
            int i2 = this.a;
            xp7VarArr[i2] = null;
            if (i2 != 2) {
                if (dq7Var.M && TextUtils.isEmpty(dq7Var.Q)) {
                    dq7Var.k0();
                }
            } else if (dq7Var.getParentActivity() != null) {
                gl.u1(dq7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dq7 dq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            dq7Var.e1();
        }
        aq7 aq7Var = this.c;
        if (i2 >= 0) {
            zp7 zp7Var = this.b;
            if (zp7Var.f3.M0() >= zp7Var.g3.E.size() - 5 && !aq7Var.n) {
                dq7Var.I0(i3, false);
            }
        }
        if (i3 == 1) {
            dq7Var.J0(aq7Var);
        }
        if (dq7Var.z0()) {
            return;
        }
        dq7Var.d1(i3);
        dq7Var.O0(i3);
        dq7Var.M0(i3);
    }
}
