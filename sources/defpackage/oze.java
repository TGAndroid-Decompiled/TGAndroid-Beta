package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oze extends c4 {
    public static final Parcelable.Creator<oze> CREATOR = new oue((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public oze(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        zf6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(1);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
