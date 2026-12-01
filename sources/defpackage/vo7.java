package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class vo7 {
    public final WeakReference a;
    public final Executor b;
    public final cx2 c;

    public vo7(cx2 cx2Var, qb3 qb3Var, Executor executor) {
        this.c = cx2Var;
        this.a = new WeakReference(qb3Var);
        this.b = executor;
    }
}
