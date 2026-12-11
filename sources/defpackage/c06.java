package defpackage;

import java.util.Iterator;
public final class c06 extends dbc {
    public final nv4 b;

    public c06(Iterator it, nv4 nv4Var) {
        super(it);
        this.b = nv4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
