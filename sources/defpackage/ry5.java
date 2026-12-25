package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ry5 extends c4 {
    public static final Parcelable.Creator<ry5> CREATOR = new xpe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ry5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
