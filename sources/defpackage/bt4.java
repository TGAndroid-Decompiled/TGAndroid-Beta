package defpackage;

import java.util.ArrayList;
public final class bt4 implements at4 {
    public final int a;
    public final dt4 b;

    public bt4(dt4 dt4Var, int i) {
        this.b = dt4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        dt4 dt4Var = this.b;
        as4 as4Var = dt4Var.z;
        int i = this.a;
        if (as4Var != null && i < 0 && as4Var.l().T(-1, 0)) {
            return false;
        }
        return dt4Var.U(arrayList, arrayList2, i, 1);
    }
}
