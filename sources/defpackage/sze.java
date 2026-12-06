package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sze extends c4 {
    public static final Parcelable.Creator<sze> CREATOR = new tue((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public sze(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        eg6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(1);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
