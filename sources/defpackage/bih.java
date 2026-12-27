package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bih extends c4 {
    public static final Parcelable.Creator<bih> CREATOR = new vbh((byte) 11);
    public final float a;
    public final int b;

    public bih(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
