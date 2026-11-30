package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class l8d extends r6d {
    public final TaskCompletionSource b;

    public l8d(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
