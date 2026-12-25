package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qbe extends oqd {
    public final byte b;
    public final TaskCompletionSource c;

    public qbe(TaskCompletionSource taskCompletionSource, byte b) {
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
                z7e.b(parcel);
                fnf.a((Status) z7e.a(parcel, Status.CREATOR), (Location) z7e.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                wq6 wq6Var = (wq6) z7e.a(parcel, wq6.CREATOR);
                z7e.b(parcel);
                Status status = wq6Var.a;
                ?? obj = new Object();
                obj.a = wq6Var;
                fnf.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
