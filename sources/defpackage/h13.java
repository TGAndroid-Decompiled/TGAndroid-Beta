package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class h13 extends c4 {
    public static final Parcelable.Creator<h13> CREATOR = new h31((byte) 10);
    public final PendingIntent a;
    public final m13 b;

    public h13(PendingIntent pendingIntent, m13 m13Var) {
        this.a = pendingIntent;
        this.b = m13Var;
        if (pendingIntent == null && m13Var == null) {
            wd6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.k(parcel, 2, this.b, i);
        u2f.s(parcel, r);
    }
}
