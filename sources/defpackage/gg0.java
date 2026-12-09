package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gg0 extends c4 {
    public static final Parcelable.Creator<gg0> CREATOR = new mve((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        int i2 = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        r7f.s(parcel, r);
    }
}
