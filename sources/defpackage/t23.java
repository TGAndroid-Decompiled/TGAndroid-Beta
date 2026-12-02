package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class t23 extends c4 {
    public static final Parcelable.Creator<t23> CREATOR = new e41((byte) 10);
    public final PendingIntent a;
    public final z23 b;

    public t23(PendingIntent pendingIntent, z23 z23Var) {
        this.a = pendingIntent;
        this.b = z23Var;
        if (pendingIntent == null && z23Var == null) {
            of6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.k(parcel, 2, this.b, i);
        w4f.s(parcel, r);
    }
}
