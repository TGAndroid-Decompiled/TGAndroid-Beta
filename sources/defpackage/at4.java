package defpackage;

import java.util.ArrayList;
public final class at4 implements zs4 {
    public final int a;
    public final ct4 b;

    public at4(ct4 ct4Var, int i) {
        this.b = ct4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ct4 ct4Var = this.b;
        zr4 zr4Var = ct4Var.z;
        int i = this.a;
        if (zr4Var != null && i < 0 && zr4Var.l().T(-1, 0)) {
            return false;
        }
        return ct4Var.U(arrayList, arrayList2, i, 1);
    }
}
