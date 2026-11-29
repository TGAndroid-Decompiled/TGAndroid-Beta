package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class jvd extends PhantomReference {
    public final Set a;
    public final sw b;

    public jvd(wj2 wj2Var, ReferenceQueue referenceQueue, Set set, sw swVar) {
        super(wj2Var, referenceQueue);
        this.a = set;
        this.b = swVar;
    }
}
