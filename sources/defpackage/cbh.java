package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cbh extends c4 {
    public static final Parcelable.Creator<cbh> CREATOR = new u0h((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public cbh(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cbh)) {
            return false;
        }
        return ((cbh) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder n = emb.n("Node{", this.b, ", id=", this.a, ", hops=");
        n.append(this.c);
        n.append(", isNearby=");
        n.append(this.d);
        n.append("}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.s(parcel, r);
    }
}
