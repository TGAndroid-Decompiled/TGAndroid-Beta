package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class sy4 implements b8b {
    public final qkc a;
    public final TaskCompletionSource b;

    public sy4(qkc qkcVar, TaskCompletionSource taskCompletionSource) {
        this.a = qkcVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(lb0 lb0Var) {
        if (lb0Var.b == 4 && !this.a.a(lb0Var)) {
            String str = lb0Var.c;
            if (str != null) {
                this.b.setResult(new cb0(lb0Var.e, lb0Var.f, str));
                return true;
            }
            i8d.i("Null token");
        }
        return false;
    }
}
