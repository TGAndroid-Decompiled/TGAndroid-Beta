package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rgf extends c4 {
    public static final Parcelable.Creator<rgf> CREATOR = new laf((byte) 11);
    public final float a;
    public final int b;

    public rgf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
