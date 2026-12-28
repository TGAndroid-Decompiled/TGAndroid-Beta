package defpackage;

import java.util.ArrayList;
public final class mh2 implements dj5 {
    public final jj5 a;
    public final uh2 b;

    public mh2(uh2 uh2Var, jj5 jj5Var) {
        this.b = uh2Var;
        this.a = jj5Var;
    }

    @Override
    public final void e(qzc qzcVar) {
        this.b.F0(qzcVar.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        uh2 uh2Var = this.b;
        uh2Var.getMessagesController().l(uh2Var.n, uh2Var, arrayList, i, new px(this, (byte) 6), new b62((byte) 1), null);
    }
}
