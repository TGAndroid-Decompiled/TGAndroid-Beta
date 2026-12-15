package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class cf8 extends c4 {
    public static final Parcelable.Creator<cf8> CREATOR = new n37((byte) 7);
    public final PendingIntent a;

    public cf8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.s(parcel, r);
    }
}
