package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ij0 extends c4 {
    public static final Parcelable.Creator<ij0> CREATOR = new l3g((byte) 18);
    public final PendingIntent a;

    public ij0(PendingIntent pendingIntent) {
        dvh.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
