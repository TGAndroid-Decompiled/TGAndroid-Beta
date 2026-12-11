package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d0f extends c4 {
    public static final Parcelable.Creator<d0f> CREATOR = new eve((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public d0f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        ih6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(1);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
