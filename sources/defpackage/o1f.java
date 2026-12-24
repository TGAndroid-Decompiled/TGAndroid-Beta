package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o1f extends c4 {
    public static final Parcelable.Creator<o1f> CREATOR = new gre((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public o1f(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o1f)) {
            return false;
        }
        return ((o1f) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder l = xyb.l("Node{", this.b, ", id=", this.a, ", hops=");
        l.append(this.c);
        l.append(", isNearby=");
        l.append(this.d);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.s(parcel, r);
    }
}
