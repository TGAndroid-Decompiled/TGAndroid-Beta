package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class mo2 extends c4 {
    public static final Parcelable.Creator<mo2> CREATOR = new sxd((byte) 1);
    public final Intent a;

    public mo2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.s(parcel, r);
    }
}
