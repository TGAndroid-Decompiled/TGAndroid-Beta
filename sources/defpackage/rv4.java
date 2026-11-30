package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class rv4 implements a3b {
    public final kfc a;
    public final TaskCompletionSource b;

    public rv4(kfc kfcVar, TaskCompletionSource taskCompletionSource) {
        this.a = kfcVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(ia0 ia0Var) {
        if (ia0Var.b == 4 && !this.a.a(ia0Var)) {
            String str = ia0Var.c;
            if (str != null) {
                this.b.setResult(new z90(ia0Var.e, ia0Var.f, str));
                return true;
            }
            m6d.h("Null token");
        }
        return false;
    }
}
