package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class pi8 extends c4 {
    public static final Parcelable.Creator<pi8> CREATOR = new j8g((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.s(parcel, r);
    }
}
