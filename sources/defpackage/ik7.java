package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ik7 extends c4 {
    public static final Parcelable.Creator<ik7> CREATOR = new lbd((byte) 1);
    public final PendingIntent a;

    public ik7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.s(parcel, r);
    }
}
