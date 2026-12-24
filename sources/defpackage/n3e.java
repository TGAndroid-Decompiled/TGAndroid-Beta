package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class n3e extends hid {
    public final byte b;
    public final TaskCompletionSource c;

    public n3e(TaskCompletionSource taskCompletionSource, byte b) {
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
                wzd.b(parcel);
                nef.a((Status) wzd.a(parcel, Status.CREATOR), (Location) wzd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                xk6 xk6Var = (xk6) wzd.a(parcel, xk6.CREATOR);
                wzd.b(parcel);
                Status status = xk6Var.a;
                ?? obj = new Object();
                obj.a = xk6Var;
                nef.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
