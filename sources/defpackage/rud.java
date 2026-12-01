package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class rud extends m9d {
    public final byte b;
    public final TaskCompletionSource c;

    public rud(TaskCompletionSource taskCompletionSource, byte b) {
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
                ard.b(parcel);
                q5f.a((Status) ard.a(parcel, Status.CREATOR), (Location) ard.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                wg6 wg6Var = (wg6) ard.a(parcel, wg6.CREATOR);
                ard.b(parcel);
                Status status = wg6Var.a;
                ?? obj = new Object();
                obj.a = wg6Var;
                q5f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
