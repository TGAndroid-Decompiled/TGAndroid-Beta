package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class bt7 {
    public final WeakReference a;
    public final Executor b;
    public final ly2 c;

    public bt7(ly2 ly2Var, ad3 ad3Var, Executor executor) {
        this.c = ly2Var;
        this.a = new WeakReference(ad3Var);
        this.b = executor;
    }
}
