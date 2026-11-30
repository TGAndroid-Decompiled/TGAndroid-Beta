package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ut2 implements yba {
    public final AtomicReference a;

    public ut2(eca ecaVar) {
        this.a = new AtomicReference(ecaVar);
    }

    @Override
    public final Iterator iterator() {
        yba ybaVar = (yba) this.a.getAndSet(null);
        if (ybaVar != null) {
            return ybaVar.iterator();
        }
        llb.g("This sequence can be consumed only once.");
        return null;
    }
}
