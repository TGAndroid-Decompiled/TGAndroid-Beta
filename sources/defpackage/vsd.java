package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vsd extends c4 {
    public static final Parcelable.Creator<vsd> CREATOR = new wa7((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public vsd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
