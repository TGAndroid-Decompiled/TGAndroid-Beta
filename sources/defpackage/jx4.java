package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class jx4 implements k5b {
    public final whc a;
    public final TaskCompletionSource b;

    public jx4(whc whcVar, TaskCompletionSource taskCompletionSource) {
        this.a = whcVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(sa0 sa0Var) {
        if (sa0Var.b == 4 && !this.a.a(sa0Var)) {
            String str = sa0Var.c;
            if (str != null) {
                this.b.setResult(new ja0(sa0Var.e, sa0Var.f, str));
                return true;
            }
            s5d.j("Null token");
        }
        return false;
    }
}
