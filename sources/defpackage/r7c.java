package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r7c extends c4 {
    public static final Parcelable.Creator<r7c> CREATOR = new ffd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
