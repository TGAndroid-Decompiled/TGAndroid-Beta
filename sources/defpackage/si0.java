package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class si0 extends c4 {
    public static final Parcelable.Creator<si0> CREATOR = new vgd((byte) 18);
    public final PendingIntent a;

    public si0(PendingIntent pendingIntent) {
        n7f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.s(parcel, r);
    }
}
