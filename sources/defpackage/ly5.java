package defpackage;

import java.util.Iterator;
public final class ly5 extends v8c {
    public final xu4 b;

    public ly5(Iterator it, xu4 xu4Var) {
        super(it);
        this.b = xu4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
