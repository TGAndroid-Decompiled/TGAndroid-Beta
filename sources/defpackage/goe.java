package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class goe extends c4 {
    public static final Parcelable.Creator<goe> CREATOR = new xde((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public goe(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof goe)) {
            return false;
        }
        return ((goe) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder l = c4c.l("Node{", this.b, ", id=", this.a, ", hops=");
        l.append(this.c);
        l.append(", isNearby=");
        l.append(this.d);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.s(parcel, r);
    }
}
