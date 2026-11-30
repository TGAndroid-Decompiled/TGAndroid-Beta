package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class jh0 extends c4 {
    public static final Parcelable.Creator<jh0> CREATOR = new p8d((byte) 18);
    public final PendingIntent a;

    public jh0(PendingIntent pendingIntent) {
        vye.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.s(parcel, r);
    }
}
