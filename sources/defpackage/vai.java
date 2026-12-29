package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class vai extends c4 {
    public static final Parcelable.Creator<vai> CREATOR = new w5i((byte) 13);
    public final PendingIntent a;

    public vai(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.s(parcel, r);
    }
}
