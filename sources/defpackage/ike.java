package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ike extends c4 {
    public static final Parcelable.Creator<ike> CREATOR = new z9e((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public ike(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ike)) {
            return false;
        }
        return ((ike) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder l = utb.l("Node{", this.b, ", id=", this.a, ", hops=");
        l.append(this.c);
        l.append(", isNearby=");
        l.append(this.d);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.s(parcel, r);
    }
}
