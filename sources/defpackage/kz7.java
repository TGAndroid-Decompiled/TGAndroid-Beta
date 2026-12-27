package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class kz7 {
    public final WeakReference a;
    public final Executor b;
    public final o03 c;

    public kz7(o03 o03Var, pf3 pf3Var, Executor executor) {
        this.c = o03Var;
        this.a = new WeakReference(pf3Var);
        this.b = executor;
    }
}
