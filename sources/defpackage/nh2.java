package defpackage;

import java.util.ArrayList;
public final class nh2 implements fj5 {
    public final lj5 a;
    public final vh2 b;

    public nh2(vh2 vh2Var, lj5 lj5Var) {
        this.b = vh2Var;
        this.a = lj5Var;
    }

    @Override
    public final void e(k2d k2dVar) {
        this.b.F0(k2dVar.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        vh2 vh2Var = this.b;
        vh2Var.getMessagesController().l(vh2Var.n, vh2Var, arrayList, i, new px(this, (byte) 6), new c62((byte) 1), null);
    }
}
