package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gie extends c4 {
    public static final Parcelable.Creator<gie> CREATOR = new w7e((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public gie(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gie)) {
            return false;
        }
        return ((gie) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = irb.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.s(parcel, r);
    }
}
