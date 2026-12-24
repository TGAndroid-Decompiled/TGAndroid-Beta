package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s5f extends c4 {
    public static final Parcelable.Creator<s5f> CREATOR = new t0f((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public s5f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        vi6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(1);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
