package defpackage;

import java.util.ArrayList;
public final class dz4 implements cz4 {
    public final int a;
    public final fz4 b;

    public dz4(fz4 fz4Var, int i) {
        this.b = fz4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        fz4 fz4Var = this.b;
        cy4 cy4Var = fz4Var.z;
        int i = this.a;
        if (cy4Var != null && i < 0 && cy4Var.l().T(-1, 0)) {
            return false;
        }
        return fz4Var.U(arrayList, arrayList2, i, 1);
    }
}
