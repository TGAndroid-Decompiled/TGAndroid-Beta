package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class bw2 implements cha {
    public final AtomicReference a;

    public bw2(iha ihaVar) {
        this.a = new AtomicReference(ihaVar);
    }

    @Override
    public final Iterator iterator() {
        cha chaVar = (cha) this.a.getAndSet(null);
        if (chaVar != null) {
            return chaVar.iterator();
        }
        irb.b("This sequence can be consumed only once.");
        return null;
    }
}
