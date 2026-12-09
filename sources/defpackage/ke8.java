package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ke8 extends c4 {
    public static final Parcelable.Creator<ke8> CREATOR = new e37((byte) 8);
    public final PendingIntent a;

    public ke8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.s(parcel, r);
    }
}
