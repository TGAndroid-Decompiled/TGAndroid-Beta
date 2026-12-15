package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class mn7 extends c4 {
    public static final Parcelable.Creator<mn7> CREATOR = new tgd((byte) 1);
    public final PendingIntent a;

    public mn7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.s(parcel, r);
    }
}
