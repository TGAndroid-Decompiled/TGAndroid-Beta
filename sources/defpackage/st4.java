package defpackage;

import java.util.ArrayList;
public final class st4 implements rt4 {
    public final int a;
    public final ut4 b;

    public st4(ut4 ut4Var, int i) {
        this.b = ut4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ut4 ut4Var = this.b;
        qs4 qs4Var = ut4Var.z;
        int i = this.a;
        if (qs4Var != null && i < 0 && qs4Var.l().T(-1, 0)) {
            return false;
        }
        return ut4Var.U(arrayList, arrayList2, i, 1);
    }
}
