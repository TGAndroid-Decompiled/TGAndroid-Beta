package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class dvd extends g4c {
    public final f4c d;

    public dvd(f4c f4cVar, pg4[] pg4VarArr, boolean z, int i) {
        super(pg4VarArr, z, i);
        this.d = f4cVar;
    }

    @Override
    public final void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(yb5Var, taskCompletionSource);
    }
}
