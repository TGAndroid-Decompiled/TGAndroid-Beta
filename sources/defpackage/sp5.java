package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sp5 extends e4 {
    public static final Parcelable.Creator<sp5> CREATOR = new cch((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public sp5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
