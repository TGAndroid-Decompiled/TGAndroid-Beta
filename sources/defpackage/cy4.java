package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class cy4 implements d6b {
    public final tic a;
    public final TaskCompletionSource b;

    public cy4(tic ticVar, TaskCompletionSource taskCompletionSource) {
        this.a = ticVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(fb0 fb0Var) {
        if (fb0Var.b == 4 && !this.a.a(fb0Var)) {
            String str = fb0Var.c;
            if (str != null) {
                this.b.setResult(new wa0(fb0Var.e, fb0Var.f, str));
                return true;
            }
            g7d.j("Null token");
        }
        return false;
    }
}
