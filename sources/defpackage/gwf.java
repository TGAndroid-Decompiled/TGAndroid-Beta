package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gwf extends dbf {
    public final byte b;
    public final TaskCompletionSource c;

    public gwf(TaskCompletionSource taskCompletionSource, byte b) {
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
                psf.b(parcel);
                t8h.a((Status) psf.a(parcel, Status.CREATOR), (Location) psf.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                sq6 sq6Var = (sq6) psf.a(parcel, sq6.CREATOR);
                psf.b(parcel);
                Status status = sq6Var.a;
                ?? obj = new Object();
                obj.a = sq6Var;
                t8h.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
