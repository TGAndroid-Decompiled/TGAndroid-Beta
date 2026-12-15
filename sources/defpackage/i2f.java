package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i2f extends c4 {
    public static final Parcelable.Creator<i2f> CREATOR = new jxe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public i2f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        hi6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
