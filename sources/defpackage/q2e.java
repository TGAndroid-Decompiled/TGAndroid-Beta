package defpackage;

import android.content.Context;
public final class q2e extends o23 {
    public final ui7 b;

    public q2e(ui7 ui7Var) {
        super((byte) 4);
        this.b = ui7Var;
    }

    @Override
    public final Object a(Object obj) {
        vkd r31Var;
        oo5 oo5Var = (oo5) obj;
        Context b = this.b.b();
        a25.b.getClass();
        if (u25.a(b) >= 204700000) {
            r31Var = new usc(b, oo5Var);
        } else {
            r31Var = new r31(b, oo5Var);
        }
        return new qle(oo5Var, r31Var, ref.c());
    }
}
