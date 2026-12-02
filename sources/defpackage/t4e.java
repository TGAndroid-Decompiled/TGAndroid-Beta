package defpackage;

import android.content.Context;
public final class t4e extends b43 {
    public final pk7 b;

    public t4e(pk7 pk7Var) {
        super((byte) 4);
        this.b = pk7Var;
    }

    @Override
    public final Object a(Object obj) {
        zmd o41Var;
        fq5 fq5Var = (fq5) obj;
        Context b = this.b.b();
        t35.b.getClass();
        if (m45.a(b) >= 204700000) {
            o41Var = new uuc(b, fq5Var);
        } else {
            o41Var = new o41(b, fq5Var);
        }
        return new sne(fq5Var, o41Var, ugf.c());
    }
}
