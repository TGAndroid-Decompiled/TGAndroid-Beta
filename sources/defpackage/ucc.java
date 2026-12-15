package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ucc extends c4 {
    public static final Parcelable.Creator<ucc> CREATOR = new okd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        o9f.l(parcel, 2, this.b);
        o9f.l(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
