package defpackage;

import java.util.Iterator;
public final class fy5 extends o9f {
    public final ru4 b;

    public fy5(Iterator it, ru4 ru4Var) {
        super(it);
        this.b = ru4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
