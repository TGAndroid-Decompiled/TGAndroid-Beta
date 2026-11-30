package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eue extends c4 {
    public static final Parcelable.Creator<eue> CREATOR = new fpe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public eue(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        kr5.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(1);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
