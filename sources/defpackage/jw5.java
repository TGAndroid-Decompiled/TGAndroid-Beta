package defpackage;

import java.util.Iterator;
public final class jw5 extends y5c {
    public final gt4 b;

    public jw5(Iterator it, gt4 gt4Var) {
        super(it);
        this.b = gt4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
