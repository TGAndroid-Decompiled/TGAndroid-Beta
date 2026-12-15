package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gm2 extends c4 {
    public static final Parcelable.Creator<gm2> CREATOR = new okd((byte) 1);
    public final Intent a;

    public gm2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.s(parcel, r);
    }
}
