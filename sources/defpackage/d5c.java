package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d5c extends c4 {
    public static final Parcelable.Creator<d5c> CREATOR = new jcd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        a1f.l(parcel, 2, this.b);
        a1f.l(parcel, 3, this.c);
        a1f.s(parcel, r);
    }
}
