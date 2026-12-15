package defpackage;

import android.content.Context;
public final class b9e extends x43 {
    public final zm7 b;

    public b9e(zm7 zm7Var) {
        super((byte) 4);
        this.b = zm7Var;
    }

    @Override
    public final Object a(Object obj) {
        hrd z41Var;
        us5 us5Var = (us5) obj;
        Context b = this.b.b();
        e65.b.getClass();
        if (x65.a(b) >= 204700000) {
            z41Var = new dzc(b, us5Var);
        } else {
            z41Var = new z41(b, us5Var);
        }
        return new ase(us5Var, z41Var, blf.c());
    }
}
