package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ll2 extends c4 {
    public static final Parcelable.Creator<ll2> CREATOR = new dgd((byte) 1);
    public final Intent a;

    public ll2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.s(parcel, r);
    }
}
