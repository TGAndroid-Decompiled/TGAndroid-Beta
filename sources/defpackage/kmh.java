package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kmh extends e4 {
    public static final Parcelable.Creator<kmh> CREATOR = new cch((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public kmh(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kmh)) {
            return false;
        }
        return ((kmh) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder o = loa.o("Node{", this.b, ", id=", this.a, ", hops=");
        o.append(this.c);
        o.append(", isNearby=");
        o.append(this.d);
        o.append("}");
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.s(parcel, r);
    }
}
