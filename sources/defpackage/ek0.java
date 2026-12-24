package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ek0 extends c4 {
    public static final Parcelable.Creator<ek0> CREATOR = new vtd((byte) 18);
    public final PendingIntent a;

    public ek0(PendingIntent pendingIntent) {
        zkf.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.s(parcel, r);
    }
}
