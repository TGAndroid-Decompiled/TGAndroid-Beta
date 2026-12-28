package defpackage;

import android.content.Context;
public final class ovg extends z33 {
    public final ym7 b;

    public ovg(ym7 ym7Var) {
        super((byte) 4);
        this.b = ym7Var;
    }

    @Override
    public final Object a(Object obj) {
        vdg h51Var;
        bt5 bt5Var = (bt5) obj;
        Context b = this.b.b();
        v75.b.getClass();
        if (o85.a(b) >= 204700000) {
            h51Var = new wlf(b, bt5Var);
        } else {
            h51Var = new h51(b, bt5Var);
        }
        return new leh(bt5Var, h51Var, n7i.c());
    }
}
