package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class qu2 implements yaa {
    public final AtomicReference a;

    public qu2(eba ebaVar) {
        this.a = new AtomicReference(ebaVar);
    }

    @Override
    public final Iterator iterator() {
        yaa yaaVar = (yaa) this.a.getAndSet(null);
        if (yaaVar != null) {
            return yaaVar.iterator();
        }
        okb.g("This sequence can be consumed only once.");
        return null;
    }
}
