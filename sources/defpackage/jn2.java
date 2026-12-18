package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class jn2 extends c4 {
    public static final Parcelable.Creator<jn2> CREATOR = new evd((byte) 1);
    public final Intent a;

    public jn2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.s(parcel, r);
    }
}
