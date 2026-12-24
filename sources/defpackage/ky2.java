package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ky2 implements tqa {
    public final AtomicReference a;

    public ky2(cra craVar) {
        this.a = new AtomicReference(craVar);
    }

    @Override
    public final Iterator iterator() {
        tqa tqaVar = (tqa) this.a.getAndSet(null);
        if (tqaVar != null) {
            return tqaVar.iterator();
        }
        w5c.h("This sequence can be consumed only once.");
        return null;
    }
}
