package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class b58 extends c4 {
    public static final Parcelable.Creator<b58> CREATOR = new jcd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        a1f.b(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
