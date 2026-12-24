package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class rtd extends xrd {
    public final TaskCompletionSource b;

    public rtd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
