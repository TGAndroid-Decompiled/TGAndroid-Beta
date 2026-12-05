package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qf0 extends c4 {
    public static final Parcelable.Creator<qf0> CREATOR = new obe((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.s(parcel, r);
    }
}
