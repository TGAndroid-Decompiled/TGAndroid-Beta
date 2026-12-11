package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ae8 extends c4 {
    public static final Parcelable.Creator<ae8> CREATOR = new s27((byte) 7);
    public final PendingIntent a;

    public ae8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.s(parcel, r);
    }
}
