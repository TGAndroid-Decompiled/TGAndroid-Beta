package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class eo2 extends c4 {
    public static final Parcelable.Creator<eo2> CREATOR = new zgf((byte) 1);
    public final Intent a;

    public eo2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.s(parcel, r);
    }
}
