package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class jgf extends c4 {
    public static final Parcelable.Creator<jgf> CREATOR = new lbf((byte) 13);
    public final PendingIntent a;

    public jgf(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.s(parcel, r);
    }
}
