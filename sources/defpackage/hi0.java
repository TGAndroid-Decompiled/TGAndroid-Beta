package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class hi0 extends c4 {
    public static final Parcelable.Creator<hi0> CREATOR = new jcd((byte) 18);
    public final PendingIntent a;

    public hi0(PendingIntent pendingIntent) {
        u2f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.s(parcel, r);
    }
}
