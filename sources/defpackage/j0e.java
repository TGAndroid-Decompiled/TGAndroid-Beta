package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class j0e extends u2f {
    public final TaskCompletionSource b;

    public j0e(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void t(rle rleVar) {
        hbf.a(rleVar.a, Boolean.TRUE, this.b);
    }

    @Override
    public final void zze() {
    }
}
