package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class kr7 {
    public final WeakReference a;
    public final Executor b;
    public final fy2 c;

    public kr7(fy2 fy2Var, tc3 tc3Var, Executor executor) {
        this.c = fy2Var;
        this.a = new WeakReference(tc3Var);
        this.b = executor;
    }
}
