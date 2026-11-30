package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class tm7 {
    public final WeakReference a;
    public final Executor b;
    public final hw2 c;

    public tm7(hw2 hw2Var, ta3 ta3Var, Executor executor) {
        this.c = hw2Var;
        this.a = new WeakReference(ta3Var);
        this.b = executor;
    }
}
