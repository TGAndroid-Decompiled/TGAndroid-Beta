package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class ey4 implements e6b {
    public final uic a;
    public final TaskCompletionSource b;

    public ey4(uic uicVar, TaskCompletionSource taskCompletionSource) {
        this.a = uicVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(gb0 gb0Var) {
        if (gb0Var.b == 4 && !this.a.a(gb0Var)) {
            String str = gb0Var.c;
            if (str != null) {
                this.b.setResult(new xa0(gb0Var.e, gb0Var.f, str));
                return true;
            }
            h7d.j("Null token");
        }
        return false;
    }
}
