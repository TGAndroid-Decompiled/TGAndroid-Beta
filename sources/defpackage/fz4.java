package defpackage;

import java.util.ArrayList;
public final class fz4 implements ez4 {
    public final int a;
    public final hz4 b;

    public fz4(hz4 hz4Var, int i) {
        this.b = hz4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        hz4 hz4Var = this.b;
        ey4 ey4Var = hz4Var.z;
        int i = this.a;
        if (ey4Var != null && i < 0 && ey4Var.l().T(-1, 0)) {
            return false;
        }
        return hz4Var.U(arrayList, arrayList2, i, 1);
    }
}
