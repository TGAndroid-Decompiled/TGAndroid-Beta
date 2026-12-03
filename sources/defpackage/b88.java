package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b88 extends c4 {
    public static final Parcelable.Creator<b88> CREATOR = new dgd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        v4f.l(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
