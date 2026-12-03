package defpackage;

import android.content.Context;
public final class s4e extends b43 {
    public final ok7 b;

    public s4e(ok7 ok7Var) {
        super((byte) 4);
        this.b = ok7Var;
    }

    @Override
    public final Object a(Object obj) {
        ymd o41Var;
        eq5 eq5Var = (eq5) obj;
        Context b = this.b.b();
        s35.b.getClass();
        if (l45.a(b) >= 204700000) {
            o41Var = new tuc(b, eq5Var);
        } else {
            o41Var = new o41(b, eq5Var);
        }
        return new rne(eq5Var, o41Var, tgf.c());
    }
}
