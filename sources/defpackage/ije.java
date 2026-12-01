package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ije extends c4 {
    public static final Parcelable.Creator<ije> CREATOR = new z8e((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public ije(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ije)) {
            return false;
        }
        return ((ije) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = nsb.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        x3f.s(parcel, r);
    }
}
