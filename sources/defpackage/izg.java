package defpackage;

import android.content.Context;
public final class izg extends a43 {
    public final do7 b;

    public izg(do7 do7Var) {
        super((byte) 4);
        this.b = do7Var;
    }

    @Override
    public final Object a(Object obj) {
        phg i51Var;
        dt5 dt5Var = (dt5) obj;
        Context b = this.b.b();
        w75.b.getClass();
        if (p85.a(b) >= 204700000) {
            i51Var = new qpf(b, dt5Var);
        } else {
            i51Var = new i51(b, dt5Var);
        }
        return new fih(dt5Var, i51Var, gbi.c());
    }
}
