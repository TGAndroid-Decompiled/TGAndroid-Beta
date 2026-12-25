package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vdf extends c4 {
    public static final Parcelable.Creator<vdf> CREATOR = new w8f((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public vdf(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        to6.k("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(1);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
