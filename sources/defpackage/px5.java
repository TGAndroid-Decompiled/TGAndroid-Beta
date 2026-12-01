package defpackage;

import java.util.Iterator;
public final class px5 extends x7c {
    public final cu4 b;

    public px5(Iterator it, cu4 cu4Var) {
        super(it);
        this.b = cu4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
