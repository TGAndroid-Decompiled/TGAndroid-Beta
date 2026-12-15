package defpackage;

import java.util.ArrayList;
public final class du4 implements cu4 {
    public final int a;
    public final fu4 b;

    public du4(fu4 fu4Var, int i) {
        this.b = fu4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        fu4 fu4Var = this.b;
        bt4 bt4Var = fu4Var.z;
        int i = this.a;
        if (bt4Var != null && i < 0 && bt4Var.l().T(-1, 0)) {
            return false;
        }
        return fu4Var.U(arrayList, arrayList2, i, 1);
    }
}
