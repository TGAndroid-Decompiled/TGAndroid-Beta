package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class bc8 extends c4 {
    public static final Parcelable.Creator<bc8> CREATOR = new zyf((byte) 16);
    public PendingIntent a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.s(parcel, r);
    }
}
