package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hsd extends d7d {
    public final byte b;
    public final TaskCompletionSource c;

    public hsd(TaskCompletionSource taskCompletionSource, byte b) {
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
                rod.b(parcel);
                g3f.a((Status) rod.a(parcel, Status.CREATOR), (Location) rod.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                of6 of6Var = (of6) rod.a(parcel, of6.CREATOR);
                rod.b(parcel);
                Status status = of6Var.a;
                ?? obj = new Object();
                obj.a = of6Var;
                g3f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
