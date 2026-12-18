package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hqd extends c4 {
    public static final Parcelable.Creator<hqd> CREATOR = new k97((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public hqd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.l(parcel, 2, this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
