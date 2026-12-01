package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class hbd extends n9d {
    public final TaskCompletionSource b;

    public hbd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
