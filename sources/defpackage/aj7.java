package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class aj7 extends c4 {
    public static final Parcelable.Creator<aj7> CREATOR = new b9d((byte) 1);
    public final PendingIntent a;

    public aj7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.s(parcel, r);
    }
}
