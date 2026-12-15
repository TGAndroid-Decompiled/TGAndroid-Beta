package defpackage;

import java.util.Iterator;
public final class d16 extends hdc {
    public final fw4 b;

    public d16(Iterator it, fw4 fw4Var) {
        super(it);
        this.b = fw4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
