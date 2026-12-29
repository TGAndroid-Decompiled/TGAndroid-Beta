package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class jt7 {
    public final WeakReference a;
    public final Executor b;
    public final wx2 c;

    public jt7(wx2 wx2Var, tc3 tc3Var, Executor executor) {
        this.c = wx2Var;
        this.a = new WeakReference(tc3Var);
        this.b = executor;
    }
}
