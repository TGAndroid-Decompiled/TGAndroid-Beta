package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class b7g extends h5g {
    public final TaskCompletionSource b;

    public b7g(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
