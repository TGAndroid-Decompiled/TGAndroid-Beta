package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ri0 extends c4 {
    public static final Parcelable.Creator<ri0> CREATOR = new xed((byte) 18);
    public final PendingIntent a;

    public ri0(PendingIntent pendingIntent) {
        o5f.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.s(parcel, r);
    }
}
