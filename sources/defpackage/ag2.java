package defpackage;

import java.util.ArrayList;
public final class ag2 implements gg5 {
    public final mg5 a;
    public final ig2 b;

    public ag2(ig2 ig2Var, mg5 mg5Var) {
        this.b = ig2Var;
        this.a = mg5Var;
    }

    @Override
    public final void e(s8d s8dVar) {
        this.b.E0(s8dVar.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ig2 ig2Var = this.b;
        ig2Var.getMessagesController().l(ig2Var.n, ig2Var, arrayList, i, new lx(this, (byte) 6), new y42((byte) 1), null);
    }
}
