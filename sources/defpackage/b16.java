package defpackage;

import java.util.Iterator;
public final class b16 extends fdc {
    public final dw4 b;

    public b16(Iterator it, dw4 dw4Var) {
        super(it);
        this.b = dw4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
