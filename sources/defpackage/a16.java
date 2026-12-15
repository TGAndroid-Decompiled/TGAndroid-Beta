package defpackage;

import java.util.Iterator;
public final class a16 extends ddc {
    public final cw4 b;

    public a16(Iterator it, cw4 cw4Var) {
        super(it);
        this.b = cw4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
