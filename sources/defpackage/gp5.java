package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gp5 extends c4 {
    public static final Parcelable.Creator<gp5> CREATOR = new a9e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public gp5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
