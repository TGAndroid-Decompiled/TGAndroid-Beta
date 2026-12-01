package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ou2 implements dda {
    public final AtomicReference a;

    public ou2(jda jdaVar) {
        this.a = new AtomicReference(jdaVar);
    }

    @Override
    public final Iterator iterator() {
        dda ddaVar = (dda) this.a.getAndSet(null);
        if (ddaVar != null) {
            return ddaVar.iterator();
        }
        rmb.g("This sequence can be consumed only once.");
        return null;
    }
}
