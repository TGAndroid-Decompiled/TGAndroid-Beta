package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ek0 extends c4 {
    public static final Parcelable.Creator<ek0> CREATOR = new msd((byte) 18);
    public final PendingIntent a;

    public ek0(PendingIntent pendingIntent) {
        rjf.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.s(parcel, r);
    }
}
