package defpackage;

import java.util.ArrayList;
public final class gu4 implements fu4 {
    public final int a;
    public final iu4 b;

    public gu4(iu4 iu4Var, int i) {
        this.b = iu4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        iu4 iu4Var = this.b;
        et4 et4Var = iu4Var.z;
        int i = this.a;
        if (et4Var != null && i < 0 && et4Var.l().T(-1, 0)) {
            return false;
        }
        return iu4Var.U(arrayList, arrayList2, i, 1);
    }
}
