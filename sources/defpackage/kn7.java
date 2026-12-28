package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class kn7 extends c4 {
    public static final Parcelable.Creator<kn7> CREATOR = new l3g((byte) 1);
    public final PendingIntent a;

    public kn7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
