package defpackage;

import java.util.ArrayList;
public final class gs4 implements fs4 {
    public final int a;
    public final is4 b;

    public gs4(is4 is4Var, int i) {
        this.b = is4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        is4 is4Var = this.b;
        fr4 fr4Var = is4Var.z;
        int i = this.a;
        if (fr4Var != null && i < 0 && fr4Var.l().T(-1, 0)) {
            return false;
        }
        return is4Var.U(arrayList, arrayList2, i, 1);
    }
}
