package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class hv2 implements zea {
    public final AtomicReference a;

    public hv2(ffa ffaVar) {
        this.a = new AtomicReference(ffaVar);
    }

    @Override
    public final Iterator iterator() {
        zea zeaVar = (zea) this.a.getAndSet(null);
        if (zeaVar != null) {
            return zeaVar.iterator();
        }
        xob.c("This sequence can be consumed only once.");
        return null;
    }
}
