package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class cq7 {
    public final WeakReference a;
    public final Executor b;
    public final ay2 c;

    public cq7(ay2 ay2Var, oc3 oc3Var, Executor executor) {
        this.c = ay2Var;
        this.a = new WeakReference(oc3Var);
        this.b = executor;
    }
}
