package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eu5 extends c4 {
    public static final Parcelable.Creator<eu5> CREATOR = new kaf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        x3f.s(parcel, r);
    }
}
