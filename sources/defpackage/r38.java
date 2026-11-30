package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class r38 extends c4 {
    public static final Parcelable.Creator<r38> CREATOR = new knf((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.s(parcel, r);
    }
}
