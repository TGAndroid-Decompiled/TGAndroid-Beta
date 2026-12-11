package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class oa8 extends c4 {
    public static final Parcelable.Creator<oa8> CREATOR = new jid((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        i7f.b(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
