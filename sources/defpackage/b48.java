package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class b48 extends c4 {
    public static final Parcelable.Creator<b48> CREATOR = new wnf((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.s(parcel, r);
    }
}
