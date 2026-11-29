package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class c23 extends c4 {
    public static final Parcelable.Creator<c23> CREATOR = new g41((byte) 10);
    public final PendingIntent a;
    public final i23 b;

    public c23(PendingIntent pendingIntent, i23 i23Var) {
        this.a = pendingIntent;
        this.b = i23Var;
        if (pendingIntent == null && i23Var == null) {
            no5.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.k(parcel, 2, this.b, i);
        m1f.s(parcel, r);
    }
}
