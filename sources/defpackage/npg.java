package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class npg extends PhantomReference {
    public final Set a;
    public final bx b;

    public npg(jk2 jk2Var, ReferenceQueue referenceQueue, Set set, bx bxVar) {
        super(jk2Var, referenceQueue);
        this.a = set;
        this.b = bxVar;
    }
}
