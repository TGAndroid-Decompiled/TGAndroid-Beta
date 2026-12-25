package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class k76 extends bw4 {
    public final AbstractCollection a;
    public final rz8 b;

    public k76(AbstractCollection abstractCollection, rz8 rz8Var) {
        this.a = abstractCollection;
        this.b = rz8Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new l76(it, this.b);
    }
}
