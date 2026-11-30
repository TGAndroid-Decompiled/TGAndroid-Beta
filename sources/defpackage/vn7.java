package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class vn7 {
    public final WeakReference a;
    public final Executor b;
    public final jw2 c;

    public vn7(jw2 jw2Var, wa3 wa3Var, Executor executor) {
        this.c = jw2Var;
        this.a = new WeakReference(wa3Var);
        this.b = executor;
    }
}
