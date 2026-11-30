package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class hj7 extends c4 {
    public static final Parcelable.Creator<hj7> CREATOR = new had((byte) 1);
    public final PendingIntent a;

    public hj7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.s(parcel, r);
    }
}
