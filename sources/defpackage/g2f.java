package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g2f extends c4 {
    public static final Parcelable.Creator<g2f> CREATOR = new hxe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public g2f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        gi6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
