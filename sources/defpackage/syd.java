package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class syd extends PhantomReference {
    public final Set a;
    public final ew b;

    public syd(ek2 ek2Var, ReferenceQueue referenceQueue, Set set, ew ewVar) {
        super(ek2Var, referenceQueue);
        this.a = set;
        this.b = ewVar;
    }
}
