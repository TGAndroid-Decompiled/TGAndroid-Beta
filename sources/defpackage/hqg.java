package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hqg extends h5g {
    public final byte b;
    public final TaskCompletionSource c;

    public hqg(TaskCompletionSource taskCompletionSource, byte b) {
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
                rmg.b(parcel);
                o3i.a((Status) rmg.a(parcel, Status.CREATOR), (Location) rmg.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                gl6 gl6Var = (gl6) rmg.a(parcel, gl6.CREATOR);
                rmg.b(parcel);
                Status status = gl6Var.a;
                ?? obj = new Object();
                obj.a = gl6Var;
                o3i.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
