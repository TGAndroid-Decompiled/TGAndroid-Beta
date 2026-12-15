package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pzd extends ked {
    public final byte b;
    public final TaskCompletionSource c;

    public pzd(TaskCompletionSource taskCompletionSource, byte b) {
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
                yvd.b(parcel);
                taf.a((Status) yvd.a(parcel, Status.CREATOR), (Location) yvd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                gk6 gk6Var = (gk6) yvd.a(parcel, gk6.CREATOR);
                yvd.b(parcel);
                Status status = gk6Var.a;
                ?? obj = new Object();
                obj.a = gk6Var;
                taf.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
