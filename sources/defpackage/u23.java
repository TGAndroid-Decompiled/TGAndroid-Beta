package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class u23 extends c4 {
    public static final Parcelable.Creator<u23> CREATOR = new f41((byte) 10);
    public final PendingIntent a;
    public final a33 b;

    public u23(PendingIntent pendingIntent, a33 a33Var) {
        this.a = pendingIntent;
        this.b = a33Var;
        if (pendingIntent == null && a33Var == null) {
            pf6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
