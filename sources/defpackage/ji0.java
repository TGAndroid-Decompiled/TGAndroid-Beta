package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ji0 extends c4 {
    public static final Parcelable.Creator<ji0> CREATOR = new b9d((byte) 18);
    public final PendingIntent a;

    public ji0(PendingIntent pendingIntent) {
        hze.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.s(parcel, r);
    }
}
