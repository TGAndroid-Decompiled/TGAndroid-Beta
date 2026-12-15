package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class b0e extends ved {
    public final byte b;
    public final TaskCompletionSource c;

    public b0e(TaskCompletionSource taskCompletionSource, byte b) {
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
                kwd.b(parcel);
                fbf.a((Status) kwd.a(parcel, Status.CREATOR), (Location) kwd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                jk6 jk6Var = (jk6) kwd.a(parcel, jk6.CREATOR);
                kwd.b(parcel);
                Status status = jk6Var.a;
                ?? obj = new Object();
                obj.a = jk6Var;
                fbf.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
