package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class q2e extends PhantomReference {
    public final Set a;
    public final pw b;

    public q2e(zk2 zk2Var, ReferenceQueue referenceQueue, Set set, pw pwVar) {
        super(zk2Var, referenceQueue);
        this.a = set;
        this.b = pwVar;
    }
}
