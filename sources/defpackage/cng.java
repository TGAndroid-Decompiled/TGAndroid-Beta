package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class cng extends bph {
    public final TaskCompletionSource b;
    public final log c;

    public cng(TaskCompletionSource taskCompletionSource, log logVar) {
        this.b = taskCompletionSource;
        this.c = logVar;
    }

    @Override
    public final void t(a8h a8hVar) {
        wzh.a(a8hVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
