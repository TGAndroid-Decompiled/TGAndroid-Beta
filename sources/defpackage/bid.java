package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class bid extends bub {
    public final aub d;

    public bid(aub aubVar, yb4[] yb4VarArr, boolean z, int i) {
        super(yb4VarArr, z, i);
        this.d = aubVar;
    }

    @Override
    public final void c(z55 z55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(z55Var, taskCompletionSource);
    }
}
