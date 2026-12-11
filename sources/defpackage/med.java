package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class med extends scd {
    public final TaskCompletionSource b;

    public med(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
