package defpackage;

import java.util.Iterator;
public final class m76 extends nmc {
    public final k15 b;

    public m76(Iterator it, k15 k15Var) {
        super(it);
        this.b = k15Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
