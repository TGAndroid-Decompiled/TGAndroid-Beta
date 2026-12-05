package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class hi0 extends c4 {
    public static final Parcelable.Creator<hi0> CREATOR = new ydd((byte) 18);
    public final PendingIntent a;

    public hi0(PendingIntent pendingIntent) {
        n4f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.s(parcel, r);
    }
}
