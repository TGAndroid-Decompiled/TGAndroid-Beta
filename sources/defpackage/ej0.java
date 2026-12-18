package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ej0 extends c4 {
    public static final Parcelable.Creator<ej0> CREATOR = new ird((byte) 18);
    public final PendingIntent a;

    public ej0(PendingIntent pendingIntent) {
        mif.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.s(parcel, r);
    }
}
