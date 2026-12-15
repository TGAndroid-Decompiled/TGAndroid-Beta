package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class pgd extends ved {
    public final TaskCompletionSource b;

    public pgd(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
