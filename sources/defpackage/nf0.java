package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nf0 extends c4 {
    public static final Parcelable.Creator<nf0> CREATOR = new vcd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m1f.m(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
