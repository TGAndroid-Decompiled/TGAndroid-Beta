package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class loe extends c4 {
    public static final Parcelable.Creator<loe> CREATOR = new y9e((byte) 27);
    public final int a;
    public final int b;

    public loe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.s(parcel, r);
    }
}
