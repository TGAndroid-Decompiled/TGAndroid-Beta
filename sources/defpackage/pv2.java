package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class pv2 implements xfa {
    public final AtomicReference a;

    public pv2(dga dgaVar) {
        this.a = new AtomicReference(dgaVar);
    }

    @Override
    public final Iterator iterator() {
        xfa xfaVar = (xfa) this.a.getAndSet(null);
        if (xfaVar != null) {
            return xfaVar.iterator();
        }
        xpb.d("This sequence can be consumed only once.");
        return null;
    }
}
