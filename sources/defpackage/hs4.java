package defpackage;

import java.util.ArrayList;
public final class hs4 implements gs4 {
    public final int a;
    public final js4 b;

    public hs4(js4 js4Var, int i) {
        this.b = js4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        js4 js4Var = this.b;
        gr4 gr4Var = js4Var.z;
        int i = this.a;
        if (gr4Var != null && i < 0 && gr4Var.l().T(-1, 0)) {
            return false;
        }
        return js4Var.U(arrayList, arrayList2, i, 1);
    }
}
