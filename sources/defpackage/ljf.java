package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ljf extends c4 {
    public static final Parcelable.Creator<ljf> CREATOR = new fdf((byte) 11);
    public final float a;
    public final int b;

    public ljf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
