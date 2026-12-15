package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gkf extends c4 {
    public static final Parcelable.Creator<gkf> CREATOR = new iff((byte) 13);
    public final PendingIntent a;

    public gkf(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.s(parcel, r);
    }
}
