package defpackage;

import java.util.Iterator;
public final class qx5 extends a8c {
    public final du4 b;

    public qx5(Iterator it, du4 du4Var) {
        super(it);
        this.b = du4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
