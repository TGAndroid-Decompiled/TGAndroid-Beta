package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eac extends c4 {
    public static final Parcelable.Creator<eac> CREATOR = new yhd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
