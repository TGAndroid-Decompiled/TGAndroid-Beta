package defpackage;

import java.util.Iterator;
public final class e06 extends jbc {
    public final pv4 b;

    public e06(Iterator it, pv4 pv4Var) {
        super(it);
        this.b = pv4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
