package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class d0e extends xed {
    public final byte b;
    public final TaskCompletionSource c;

    public d0e(TaskCompletionSource taskCompletionSource, byte b) {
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
                mwd.b(parcel);
                hbf.a((Status) mwd.a(parcel, Status.CREATOR), (Location) mwd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                lk6 lk6Var = (lk6) mwd.a(parcel, lk6.CREATOR);
                mwd.b(parcel);
                Status status = lk6Var.a;
                ?? obj = new Object();
                obj.a = lk6Var;
                hbf.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
