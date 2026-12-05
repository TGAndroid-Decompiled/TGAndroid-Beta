package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gxd extends acd {
    public final byte b;
    public final TaskCompletionSource c;

    public gxd(TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        switch (b) {
            case 1:
                this.c = taskCompletionSource;
                super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 8);
                return;
            default:
                this.c = taskCompletionSource;
                return;
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                qtd.b(parcel);
                i8f.a((Status) qtd.a(parcel, Status.CREATOR), (Location) qtd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                bi6 bi6Var = (bi6) qtd.a(parcel, bi6.CREATOR);
                qtd.b(parcel);
                Status status = bi6Var.a;
                ?? obj = new Object();
                obj.a = bi6Var;
                i8f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
