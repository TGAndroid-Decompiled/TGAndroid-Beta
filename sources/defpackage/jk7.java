package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class jk7 extends e4 {
    public static final Parcelable.Creator<jk7> CREATOR = new veg((byte) 1);
    public final PendingIntent a;

    public jk7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.s(parcel, r);
    }
}
