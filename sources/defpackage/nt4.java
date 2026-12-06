package defpackage;

import java.util.ArrayList;
public final class nt4 implements mt4 {
    public final int a;
    public final pt4 b;

    public nt4(pt4 pt4Var, int i) {
        this.b = pt4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        pt4 pt4Var = this.b;
        ks4 ks4Var = pt4Var.z;
        int i = this.a;
        if (ks4Var != null && i < 0 && ks4Var.l().T(-1, 0)) {
            return false;
        }
        return pt4Var.U(arrayList, arrayList2, i, 1);
    }
}
