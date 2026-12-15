package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class amf extends c4 {
    public static final Parcelable.Creator<amf> CREATOR = new uff((byte) 11);
    public final float a;
    public final int b;

    public amf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.s(parcel, r);
    }
}
