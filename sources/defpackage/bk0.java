package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class bk0 extends c4 {
    public static final Parcelable.Creator<bk0> CREATOR = new bdf((byte) 18);
    public final PendingIntent a;

    public bk0(PendingIntent pendingIntent) {
        g4h.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.s(parcel, r);
    }
}
