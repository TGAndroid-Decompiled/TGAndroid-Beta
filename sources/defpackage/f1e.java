package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class f1e extends PhantomReference {
    public final Set a;
    public final pw b;

    public f1e(nk2 nk2Var, ReferenceQueue referenceQueue, Set set, pw pwVar) {
        super(nk2Var, referenceQueue);
        this.a = set;
        this.b = pwVar;
    }
}
