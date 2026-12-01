package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i78 extends c4 {
    public static final Parcelable.Creator<i78> CREATOR = new bfd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        int i2 = this.a;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u3f.l(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
