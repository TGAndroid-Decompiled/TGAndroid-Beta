package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class iff extends c4 {
    public static final Parcelable.Creator<iff> CREATOR = new kaf((byte) 13);
    public final PendingIntent a;

    public iff(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.s(parcel, r);
    }
}
