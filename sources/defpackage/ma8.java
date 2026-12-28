package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ma8 extends c4 {
    public static final Parcelable.Creator<ma8> CREATOR = new xhi((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
