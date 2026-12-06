package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class mfd extends orb {
    public final nrb d;

    public mfd(nrb nrbVar, eb4[] eb4VarArr, boolean z, int i) {
        super(eb4VarArr, z, i);
        this.d = nrbVar;
    }

    @Override
    public final void c(c45 c45Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(c45Var, taskCompletionSource);
    }
}
