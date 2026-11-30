package defpackage;

import java.util.Iterator;
public final class ov5 extends o5c {
    public final bt4 b;

    public ov5(Iterator it, bt4 bt4Var) {
        super(it);
        this.b = bt4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
