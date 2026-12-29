package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ij0 extends c4 {
    public static final Parcelable.Creator<ij0> CREATOR = new f7g((byte) 18);
    public final PendingIntent a;

    public ij0(PendingIntent pendingIntent) {
        ryh.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.s(parcel, r);
    }
}
