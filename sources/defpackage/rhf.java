package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rhf extends c4 {
    public static final Parcelable.Creator<rhf> CREATOR = new lbf((byte) 11);
    public final float a;
    public final int b;

    public rhf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.s(parcel, r);
    }
}
