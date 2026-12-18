package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class dh8 extends c4 {
    public static final Parcelable.Creator<dh8> CREATOR = new x5g((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.s(parcel, r);
    }
}
