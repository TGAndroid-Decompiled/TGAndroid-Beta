package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cf0 extends c4 {
    public static final Parcelable.Creator<cf0> CREATOR = new w8e((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        int i2 = this.a;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.l(parcel, 5, this.d);
        u3f.s(parcel, r);
    }
}
