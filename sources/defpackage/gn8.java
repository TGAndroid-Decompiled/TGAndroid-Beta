package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gn8 extends c4 {
    public static final Parcelable.Creator<gn8> CREATOR = new oa7((byte) 7);
    public final PendingIntent a;

    public gn8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.s(parcel, r);
    }
}
