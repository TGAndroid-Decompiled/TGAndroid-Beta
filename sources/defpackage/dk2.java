package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class dk2 extends e4 {
    public static final Parcelable.Creator<dk2> CREATOR = new pig((byte) 1);
    public final Intent a;

    public dk2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.s(parcel, r);
    }
}
