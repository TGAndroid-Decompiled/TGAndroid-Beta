package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class mi0 extends c4 {
    public static final Parcelable.Creator<mi0> CREATOR = new eed((byte) 18);
    public final PendingIntent a;

    public mi0(PendingIntent pendingIntent) {
        r4f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.s(parcel, r);
    }
}
