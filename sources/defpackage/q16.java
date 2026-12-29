package defpackage;

import java.util.Iterator;
public final class q16 extends e1f {
    public final hx4 b;

    public q16(Iterator it, hx4 hx4Var) {
        super(it);
        this.b = hx4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
