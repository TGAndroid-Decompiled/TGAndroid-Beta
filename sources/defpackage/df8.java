package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class df8 extends c4 {
    public static final Parcelable.Creator<df8> CREATOR = new r37((byte) 8);
    public final PendingIntent a;

    public df8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
