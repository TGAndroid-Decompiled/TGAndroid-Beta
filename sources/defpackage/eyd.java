package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class eyd extends zcd {
    public final byte b;
    public final TaskCompletionSource c;

    public eyd(TaskCompletionSource taskCompletionSource, byte b) {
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
                nud.b(parcel);
                i9f.a((Status) nud.a(parcel, Status.CREATOR), (Location) nud.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                lj6 lj6Var = (lj6) nud.a(parcel, lj6.CREATOR);
                nud.b(parcel);
                Status status = lj6Var.a;
                ?? obj = new Object();
                obj.a = lj6Var;
                i9f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
