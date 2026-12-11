package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class uy4 implements s8b {
    public final blc a;
    public final TaskCompletionSource b;

    public uy4(blc blcVar, TaskCompletionSource taskCompletionSource) {
        this.a = blcVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(qb0 qb0Var) {
        if (qb0Var.b == 4 && !this.a.a(qb0Var)) {
            String str = qb0Var.c;
            if (str != null) {
                this.b.setResult(new hb0(qb0Var.e, qb0Var.f, str));
                return true;
            }
            t8d.i("Null token");
        }
        return false;
    }
}
