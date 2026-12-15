package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ma8 extends c4 {
    public static final Parcelable.Creator<ma8> CREATOR = new rvf((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.s(parcel, r);
    }
}
