package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qji extends e4 {
    public static final Parcelable.Creator<qji> CREATOR = new kdi((byte) 11);
    public final float a;
    public final int b;

    public qji(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.s(parcel, r);
    }
}
