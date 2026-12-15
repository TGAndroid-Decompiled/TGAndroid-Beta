package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class lz4 implements jab {
    public final dnc a;
    public final TaskCompletionSource b;

    public lz4(dnc dncVar, TaskCompletionSource taskCompletionSource) {
        this.a = dncVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            zad.f("Null token");
        }
        return false;
    }
}
