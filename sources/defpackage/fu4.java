package defpackage;

import java.util.ArrayList;
public final class fu4 implements eu4 {
    public final int a;
    public final hu4 b;

    public fu4(hu4 hu4Var, int i) {
        this.b = hu4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        hu4 hu4Var = this.b;
        et4 et4Var = hu4Var.z;
        int i = this.a;
        if (et4Var != null && i < 0 && et4Var.l().T(-1, 0)) {
            return false;
        }
        return hu4Var.U(arrayList, arrayList2, i, 1);
    }
}
