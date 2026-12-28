package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class m05 implements r8b {
    public final h8f a;
    public final TaskCompletionSource b;

    public m05(h8f h8fVar, TaskCompletionSource taskCompletionSource) {
        this.a = h8fVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(kc0 kc0Var) {
        if (kc0Var.b == 4 && !this.a.a(kc0Var)) {
            String str = kc0Var.c;
            if (str != null) {
                this.b.setResult(new bc0(kc0Var.e, kc0Var.f, str));
                return true;
            }
            i1g.h("Null token");
        }
        return false;
    }
}
