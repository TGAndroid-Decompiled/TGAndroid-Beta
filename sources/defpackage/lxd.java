package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class lxd extends gcd {
    public final byte b;
    public final TaskCompletionSource c;

    public lxd(TaskCompletionSource taskCompletionSource, byte b) {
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
                vtd.b(parcel);
                n8f.a((Status) vtd.a(parcel, Status.CREATOR), (Location) vtd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                gi6 gi6Var = (gi6) vtd.a(parcel, gi6.CREATOR);
                vtd.b(parcel);
                Status status = gi6Var.a;
                ?? obj = new Object();
                obj.a = gi6Var;
                n8f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
