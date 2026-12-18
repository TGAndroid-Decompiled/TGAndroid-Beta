package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class u43 extends c4 {
    public static final Parcelable.Creator<u43> CREATOR = new g51((byte) 10);
    public final PendingIntent a;
    public final z43 b;

    public u43(PendingIntent pendingIntent, z43 z43Var) {
        this.a = pendingIntent;
        this.b = z43Var;
        if (pendingIntent == null && z43Var == null) {
            nn6.k("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.k(parcel, 2, this.b, i);
        hkf.s(parcel, r);
    }
}
