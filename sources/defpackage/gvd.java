package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class gvd extends jxe {
    public final TaskCompletionSource b;
    public final nwd c;

    public gvd(TaskCompletionSource taskCompletionSource, nwd nwdVar) {
        this.b = taskCompletionSource;
        this.c = nwdVar;
    }

    @Override
    public final void t(fge fgeVar) {
        q5f.a(fgeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
