package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hp5 extends c4 {
    public static final Parcelable.Creator<hp5> CREATOR = new z8e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public hp5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
