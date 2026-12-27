package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ukg extends c4 {
    public static final Parcelable.Creator<ukg> CREATOR = new mag((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public ukg(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ukg)) {
            return false;
        }
        return ((ukg) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = ayb.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.s(parcel, r);
    }
}
