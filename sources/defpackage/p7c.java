package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p7c extends c4 {
    public static final Parcelable.Creator<p7c> CREATOR = new efd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        x3f.l(parcel, 2, this.b);
        x3f.l(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
