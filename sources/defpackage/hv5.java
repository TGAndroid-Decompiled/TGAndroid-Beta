package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hv5 extends c4 {
    public static final Parcelable.Creator<hv5> CREATOR = new zcf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q6f.s(parcel, r);
    }
}
