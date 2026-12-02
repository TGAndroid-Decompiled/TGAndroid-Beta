package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gi0 extends c4 {
    public static final Parcelable.Creator<gi0> CREATOR = new kcd((byte) 18);
    public final PendingIntent a;

    public gi0(PendingIntent pendingIntent) {
        v2f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.s(parcel, r);
    }
}
