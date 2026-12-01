package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class th0 extends c4 {
    public static final Parcelable.Creator<th0> CREATOR = new lbd((byte) 18);
    public final PendingIntent a;

    public th0(PendingIntent pendingIntent) {
        x1f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.s(parcel, r);
    }
}
