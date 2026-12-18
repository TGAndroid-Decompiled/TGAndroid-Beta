package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hxc extends c4 {
    public static final Parcelable.Creator<hxc> CREATOR = new k97((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public hxc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hxc)) {
            return false;
        }
        hxc hxcVar = (hxc) obj;
        if (this.a == hxcVar.a && j36.a(this.b, hxcVar.b) && this.c == hxcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return xv2.k(this.a * 31, 31, this.b) + this.c;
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
