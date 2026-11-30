package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ntd extends j8d {
    public final byte b;
    public final TaskCompletionSource c;

    public ntd(TaskCompletionSource taskCompletionSource, byte b) {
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
                xpd.b(parcel);
                n4f.a((Status) xpd.a(parcel, Status.CREATOR), (Location) xpd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                yf6 yf6Var = (yf6) xpd.a(parcel, yf6.CREATOR);
                xpd.b(parcel);
                Status status = yf6Var.a;
                ?? obj = new Object();
                obj.a = yf6Var;
                n4f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
