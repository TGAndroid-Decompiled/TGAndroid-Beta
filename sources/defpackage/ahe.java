package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ahe extends c4 {
    public static final Parcelable.Creator<ahe> CREATOR = new q6e((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public ahe(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ahe)) {
            return false;
        }
        return ((ahe) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder l = yqb.l("Node{", this.b, ", id=", this.a, ", hops=");
        l.append(this.c);
        l.append(", isNearby=");
        l.append(this.d);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.s(parcel, r);
    }
}
