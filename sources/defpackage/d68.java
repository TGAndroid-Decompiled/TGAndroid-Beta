package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class d68 extends c4 {
    public static final Parcelable.Creator<d68> CREATOR = new fqf((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.s(parcel, r);
    }
}
