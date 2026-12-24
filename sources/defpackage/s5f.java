package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s5f extends c4 {
    public static final Parcelable.Creator<s5f> CREATOR = new gre((byte) 27);
    public final int a;
    public final int b;

    public s5f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.s(parcel, r);
    }
}
