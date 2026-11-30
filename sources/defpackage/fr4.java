package defpackage;

import java.util.ArrayList;
public final class fr4 implements er4 {
    public final int a;
    public final hr4 b;

    public fr4(hr4 hr4Var, int i) {
        this.b = hr4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        hr4 hr4Var = this.b;
        eq4 eq4Var = hr4Var.z;
        int i = this.a;
        if (eq4Var != null && i < 0 && eq4Var.l().T(-1, 0)) {
            return false;
        }
        return hr4Var.U(arrayList, arrayList2, i, 1);
    }
}
