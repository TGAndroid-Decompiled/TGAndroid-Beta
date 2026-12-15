package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class egd extends ked {
    public final TaskCompletionSource b;

    public egd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
