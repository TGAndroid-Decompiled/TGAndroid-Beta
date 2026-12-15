package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class bw2 implements iha {
    public final AtomicReference a;

    public bw2(oha ohaVar) {
        this.a = new AtomicReference(ohaVar);
    }

    @Override
    public final Iterator iterator() {
        iha ihaVar = (iha) this.a.getAndSet(null);
        if (ihaVar != null) {
            return ihaVar.iterator();
        }
        vrb.b("This sequence can be consumed only once.");
        return null;
    }
}
