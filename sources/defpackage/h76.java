package defpackage;

import java.util.Iterator;
public final class h76 extends z6e {
    public final g15 b;

    public h76(Iterator it, g15 g15Var) {
        super(it);
        this.b = g15Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
