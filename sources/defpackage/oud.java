package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class oud extends j9d {
    public final byte b;
    public final TaskCompletionSource c;

    public oud(TaskCompletionSource taskCompletionSource, byte b) {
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
                xqd.b(parcel);
                n5f.a((Status) xqd.a(parcel, Status.CREATOR), (Location) xqd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                vg6 vg6Var = (vg6) xqd.a(parcel, vg6.CREATOR);
                xqd.b(parcel);
                Status status = vg6Var.a;
                ?? obj = new Object();
                obj.a = vg6Var;
                n5f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
