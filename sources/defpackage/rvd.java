package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class rvd extends mad {
    public final byte b;
    public final TaskCompletionSource c;

    public rvd(TaskCompletionSource taskCompletionSource, byte b) {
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
                bsd.b(parcel);
                q6f.a((Status) bsd.a(parcel, Status.CREATOR), (Location) bsd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                qh6 qh6Var = (qh6) bsd.a(parcel, qh6.CREATOR);
                bsd.b(parcel);
                Status status = qh6Var.a;
                ?? obj = new Object();
                obj.a = qh6Var;
                q6f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
