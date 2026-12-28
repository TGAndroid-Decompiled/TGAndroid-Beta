package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class roh extends c4 {
    public static final Parcelable.Creator<roh> CREATOR = new sjh((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public roh(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        ji6.l("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(1);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
