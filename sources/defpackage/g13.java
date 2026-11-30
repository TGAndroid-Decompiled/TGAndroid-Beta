package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class g13 extends c4 {
    public static final Parcelable.Creator<g13> CREATOR = new h31((byte) 10);
    public final PendingIntent a;
    public final l13 b;

    public g13(PendingIntent pendingIntent, l13 l13Var) {
        this.a = pendingIntent;
        this.b = l13Var;
        if (pendingIntent == null && l13Var == null) {
            kr5.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.k(parcel, 2, this.b, i);
        a1f.s(parcel, r);
    }
}
