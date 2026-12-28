package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class kv2 implements iga {
    public final AtomicReference a;

    public kv2(rga rgaVar) {
        this.a = new AtomicReference(rgaVar);
    }

    @Override
    public final Iterator iterator() {
        iga igaVar = (iga) this.a.getAndSet(null);
        if (igaVar != null) {
            return igaVar.iterator();
        }
        vce.b("This sequence can be consumed only once.");
        return null;
    }
}
