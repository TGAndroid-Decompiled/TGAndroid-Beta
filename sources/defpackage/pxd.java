package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class pxd extends PhantomReference {
    public final Set a;
    public final rv b;

    public pxd(rj2 rj2Var, ReferenceQueue referenceQueue, Set set, rv rvVar) {
        super(rj2Var, referenceQueue);
        this.a = set;
        this.b = rvVar;
    }
}
