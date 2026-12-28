package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class c7i extends c4 {
    public static final Parcelable.Creator<c7i> CREATOR = new d2i((byte) 13);
    public final PendingIntent a;

    public c7i(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
