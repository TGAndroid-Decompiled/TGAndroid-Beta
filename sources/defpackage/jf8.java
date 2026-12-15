package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class jf8 extends c4 {
    public static final Parcelable.Creator<jf8> CREATOR = new t37((byte) 8);
    public final PendingIntent a;

    public jf8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.s(parcel, r);
    }
}
