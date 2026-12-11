package defpackage;

import java.util.ArrayList;
public final class qt4 implements pt4 {
    public final int a;
    public final st4 b;

    public qt4(st4 st4Var, int i) {
        this.b = st4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        st4 st4Var = this.b;
        os4 os4Var = st4Var.z;
        int i = this.a;
        if (os4Var != null && i < 0 && os4Var.l().T(-1, 0)) {
            return false;
        }
        return st4Var.U(arrayList, arrayList2, i, 1);
    }
}
