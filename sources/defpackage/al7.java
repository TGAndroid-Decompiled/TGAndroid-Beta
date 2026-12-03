package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class al7 extends c4 {
    public static final Parcelable.Creator<al7> CREATOR = new jcd((byte) 1);
    public final PendingIntent a;

    public al7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.s(parcel, r);
    }
}
