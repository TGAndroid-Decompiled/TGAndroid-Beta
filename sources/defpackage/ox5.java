package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ox5 extends c4 {
    public static final Parcelable.Creator<ox5> CREATOR = new roe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ox5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
