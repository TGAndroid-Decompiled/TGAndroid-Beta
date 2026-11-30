package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ds5 extends c4 {
    public static final Parcelable.Creator<ds5> CREATOR = new q7f((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.s(parcel, r);
    }
}
