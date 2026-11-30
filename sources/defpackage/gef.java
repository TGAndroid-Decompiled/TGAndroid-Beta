package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gef extends c4 {
    public static final Parcelable.Creator<gef> CREATOR = new i9f((byte) 13);
    public final PendingIntent a;

    public gef(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.s(parcel, r);
    }
}
