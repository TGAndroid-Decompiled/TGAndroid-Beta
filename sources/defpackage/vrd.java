package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vrd extends r6d {
    public final byte b;
    public final TaskCompletionSource c;

    public vrd(TaskCompletionSource taskCompletionSource, byte b) {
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
                fod.b(parcel);
                u2f.a((Status) fod.a(parcel, Status.CREATOR), (Location) fod.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                te6 te6Var = (te6) fod.a(parcel, te6.CREATOR);
                fod.b(parcel);
                Status status = te6Var.a;
                ?? obj = new Object();
                obj.a = te6Var;
                u2f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
