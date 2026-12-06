package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class dif extends c4 {
    public static final Parcelable.Creator<dif> CREATOR = new fdf((byte) 13);
    public final PendingIntent a;

    public dif(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.s(parcel, r);
    }
}
