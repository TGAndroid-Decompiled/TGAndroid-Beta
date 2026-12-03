package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qvd extends lad {
    public final byte b;
    public final TaskCompletionSource c;

    public qvd(TaskCompletionSource taskCompletionSource, byte b) {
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
                asd.b(parcel);
                p6f.a((Status) asd.a(parcel, Status.CREATOR), (Location) asd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                rh6 rh6Var = (rh6) asd.a(parcel, rh6.CREATOR);
                asd.b(parcel);
                Status status = rh6Var.a;
                ?? obj = new Object();
                obj.a = rh6Var;
                p6f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
