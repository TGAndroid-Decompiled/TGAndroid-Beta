package defpackage;

import java.util.ArrayList;
public final class av4 implements zu4 {
    public final int a;
    public final cv4 b;

    public av4(cv4 cv4Var, int i) {
        this.b = cv4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        cv4 cv4Var = this.b;
        au4 au4Var = cv4Var.z;
        int i = this.a;
        if (au4Var != null && i < 0 && au4Var.l().T(-1, 0)) {
            return false;
        }
        return cv4Var.U(arrayList, arrayList2, i, 1);
    }
}
