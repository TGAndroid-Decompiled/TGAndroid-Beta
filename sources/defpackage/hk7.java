package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class hk7 extends c4 {
    public static final Parcelable.Creator<hk7> CREATOR = new hbd((byte) 1);
    public final PendingIntent a;

    public hk7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.s(parcel, r);
    }
}
