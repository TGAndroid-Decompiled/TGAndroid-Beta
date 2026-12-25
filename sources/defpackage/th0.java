package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class th0 extends c4 {
    public static final Parcelable.Creator<th0> CREATOR = new w8f((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        int i2 = this.c;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        nlf.s(parcel, r);
    }
}
