package defpackage;

import java.util.Iterator;
public final class o16 extends wfc {
    public final kw4 b;

    public o16(Iterator it, kw4 kw4Var) {
        super(it);
        this.b = kw4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
