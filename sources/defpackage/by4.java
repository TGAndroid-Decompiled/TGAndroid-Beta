package defpackage;

import java.util.ArrayList;
public final class by4 implements ay4 {
    public final int a;
    public final dy4 b;

    public by4(dy4 dy4Var, int i) {
        this.b = dy4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        dy4 dy4Var = this.b;
        ax4 ax4Var = dy4Var.z;
        int i = this.a;
        if (ax4Var != null && i < 0 && ax4Var.l().T(-1, 0)) {
            return false;
        }
        return dy4Var.U(arrayList, arrayList2, i, 1);
    }
}
