package defpackage;

import java.util.ArrayList;
public final class ms4 implements ls4 {
    public final int a;
    public final os4 b;

    public ms4(os4 os4Var, int i) {
        this.b = os4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        os4 os4Var = this.b;
        mr4 mr4Var = os4Var.z;
        int i = this.a;
        if (mr4Var != null && i < 0 && mr4Var.l().T(-1, 0)) {
            return false;
        }
        return os4Var.U(arrayList, arrayList2, i, 1);
    }
}
