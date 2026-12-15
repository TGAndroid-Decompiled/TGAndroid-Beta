package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vb8 extends c4 {
    public static final Parcelable.Creator<vb8> CREATOR = new qkd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q9f.l(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
