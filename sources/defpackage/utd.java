package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class utd extends a3c {
    public final z2c d;

    public utd(z2c z2cVar, ng4[] ng4VarArr, boolean z, int i) {
        super(ng4VarArr, z, i);
        this.d = z2cVar;
    }

    @Override
    public final void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(vb5Var, taskCompletionSource);
    }
}
