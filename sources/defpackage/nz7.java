package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class nz7 {
    public final WeakReference a;
    public final Executor b;
    public final w03 c;

    public nz7(w03 w03Var, xf3 xf3Var, Executor executor) {
        this.c = w03Var;
        this.a = new WeakReference(xf3Var);
        this.b = executor;
    }
}
