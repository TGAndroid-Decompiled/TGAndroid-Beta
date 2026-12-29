package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class n05 implements kab {
    public final ybf a;
    public final TaskCompletionSource b;

    public n05(ybf ybfVar, TaskCompletionSource taskCompletionSource) {
        this.a = ybfVar;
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
            i3g.j("Null token");
        }
        return false;
    }
}
