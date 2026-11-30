package defpackage;

import java.util.ArrayList;
public final class kr4 implements jr4 {
    public final int a;
    public final mr4 b;

    public kr4(mr4 mr4Var, int i) {
        this.b = mr4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        mr4 mr4Var = this.b;
        jq4 jq4Var = mr4Var.z;
        int i = this.a;
        if (jq4Var != null && i < 0 && jq4Var.l().T(-1, 0)) {
            return false;
        }
        return mr4Var.U(arrayList, arrayList2, i, 1);
    }
}
