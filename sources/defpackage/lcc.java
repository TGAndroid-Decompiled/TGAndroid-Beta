package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lcc extends c4 {
    public static final Parcelable.Creator<lcc> CREATOR = new dkd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
