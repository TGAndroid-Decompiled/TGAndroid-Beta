package defpackage;

import android.content.Context;
public final class s4e extends c43 {
    public final pk7 b;

    public s4e(pk7 pk7Var) {
        super((byte) 4);
        this.b = pk7Var;
    }

    @Override
    public final Object a(Object obj) {
        ymd p41Var;
        gq5 gq5Var = (gq5) obj;
        Context b = this.b.b();
        u35.b.getClass();
        if (n45.a(b) >= 204700000) {
            p41Var = new uuc(b, gq5Var);
        } else {
            p41Var = new p41(b, gq5Var);
        }
        return new rne(gq5Var, p41Var, tgf.c());
    }
}
