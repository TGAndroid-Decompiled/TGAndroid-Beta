package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class n76 extends dw4 {
    public final AbstractCollection a;
    public final q09 b;

    public n76(AbstractCollection abstractCollection, q09 q09Var) {
        this.a = abstractCollection;
        this.b = q09Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new o76(it, this.b);
    }
}
