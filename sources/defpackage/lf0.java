package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lf0 extends c4 {
    public static final Parcelable.Creator<lf0> CREATOR = new shd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q6f.m(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
