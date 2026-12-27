package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kyg extends c4 {
    public static final Parcelable.Creator<kyg> CREATOR = new ltg((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public kyg(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        po6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(1);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
