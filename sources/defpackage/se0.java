package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class se0 extends c4 {
    public static final Parcelable.Creator<se0> CREATOR = new d6e((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.s(parcel, r);
    }
}
