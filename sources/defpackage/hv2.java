package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class hv2 implements rda {
    public final AtomicReference a;

    public hv2(xda xdaVar) {
        this.a = new AtomicReference(xdaVar);
    }

    @Override
    public final Iterator iterator() {
        rda rdaVar = (rda) this.a.getAndSet(null);
        if (rdaVar != null) {
            return rdaVar.iterator();
        }
        jnb.g("This sequence can be consumed only once.");
        return null;
    }
}
