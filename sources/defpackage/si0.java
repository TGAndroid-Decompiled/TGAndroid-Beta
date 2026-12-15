package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class si0 extends c4 {
    public static final Parcelable.Creator<si0> CREATOR = new rgd((byte) 18);
    public final PendingIntent a;

    public si0(PendingIntent pendingIntent) {
        j7f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.s(parcel, r);
    }
}
