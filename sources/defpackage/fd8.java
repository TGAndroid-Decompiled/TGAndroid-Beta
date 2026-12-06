package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class fd8 extends c4 {
    public static final Parcelable.Creator<fd8> CREATOR = new a27((byte) 8);
    public final PendingIntent a;

    public fd8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.s(parcel, r);
    }
}
