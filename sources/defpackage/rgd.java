package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class rgd extends xed {
    public final TaskCompletionSource b;

    public rgd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
