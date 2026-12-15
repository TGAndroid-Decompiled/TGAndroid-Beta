package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class on7 extends c4 {
    public static final Parcelable.Creator<on7> CREATOR = new vgd((byte) 1);
    public final PendingIntent a;

    public on7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.s(parcel, r);
    }
}
