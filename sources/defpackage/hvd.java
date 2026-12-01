package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class hvd extends kxe {
    public final TaskCompletionSource b;
    public final owd c;

    public hvd(TaskCompletionSource taskCompletionSource, owd owdVar) {
        this.b = taskCompletionSource;
        this.c = owdVar;
    }

    @Override
    public final void t(gge ggeVar) {
        r5f.a(ggeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
