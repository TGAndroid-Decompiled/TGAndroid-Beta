package defpackage;

import java.util.ArrayList;
public final class jt4 implements it4 {
    public final int a;
    public final lt4 b;

    public jt4(lt4 lt4Var, int i) {
        this.b = lt4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        lt4 lt4Var = this.b;
        is4 is4Var = lt4Var.z;
        int i = this.a;
        if (is4Var != null && i < 0 && is4Var.l().T(-1, 0)) {
            return false;
        }
        return lt4Var.U(arrayList, arrayList2, i, 1);
    }
}
