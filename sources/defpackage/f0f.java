package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f0f extends c4 {
    public static final Parcelable.Creator<f0f> CREATOR = new xpe((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public f0f(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0f)) {
            return false;
        }
        return ((f0f) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = bxb.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.s(parcel, r);
    }
}
