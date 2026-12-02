package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class moe extends c4 {
    public static final Parcelable.Creator<moe> CREATOR = new z9e((byte) 27);
    public final int a;
    public final int b;

    public moe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.s(parcel, r);
    }
}
