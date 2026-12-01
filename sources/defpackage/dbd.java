package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class dbd extends j9d {
    public final TaskCompletionSource b;

    public dbd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
