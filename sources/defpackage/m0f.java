package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m0f extends c4 {
    public static final Parcelable.Creator<m0f> CREATOR = new mve((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public m0f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        jh6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(1);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
