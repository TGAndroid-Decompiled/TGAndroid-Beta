package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class cy2 implements lqa {
    public final AtomicReference a;

    public cy2(uqa uqaVar) {
        this.a = new AtomicReference(uqaVar);
    }

    @Override
    public final Iterator iterator() {
        lqa lqaVar = (lqa) this.a.getAndSet(null);
        if (lqaVar != null) {
            return lqaVar.iterator();
        }
        dld.b("This sequence can be consumed only once.");
        return null;
    }
}
