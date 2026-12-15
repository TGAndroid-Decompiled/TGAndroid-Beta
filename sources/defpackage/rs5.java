package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rs5 extends c4 {
    public static final Parcelable.Creator<rs5> CREATOR = new jee((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public rs5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
