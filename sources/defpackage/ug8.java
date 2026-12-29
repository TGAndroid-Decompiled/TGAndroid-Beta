package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ug8 extends c4 {
    public static final Parcelable.Creator<ug8> CREATOR = new y47((byte) 7);
    public final PendingIntent a;

    public ug8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.s(parcel, r);
    }
}
