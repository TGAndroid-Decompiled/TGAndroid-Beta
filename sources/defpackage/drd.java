package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class drd extends jpd {
    public final TaskCompletionSource b;

    public drd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
