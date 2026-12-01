package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ab8 extends c4 {
    public static final Parcelable.Creator<ab8> CREATOR = new p07((byte) 8);
    public final PendingIntent a;

    public ab8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.s(parcel, r);
    }
}
