package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class reg extends xcg {
    public final TaskCompletionSource b;

    public reg(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
