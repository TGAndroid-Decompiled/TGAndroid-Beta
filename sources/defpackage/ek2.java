package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ek2 extends c4 {
    public static final Parcelable.Creator<ek2> CREATOR = new jcd((byte) 1);
    public final Intent a;

    public ek2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.s(parcel, r);
    }
}
