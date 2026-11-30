package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gn5 extends c4 {
    public static final Parcelable.Creator<gn5> CREATOR = new d6e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public gn5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
