package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i68 extends c4 {
    public static final Parcelable.Creator<i68> CREATOR = new bed((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
