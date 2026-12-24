package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cse extends c4 {
    public static final Parcelable.Creator<cse> CREATOR = new uhe((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public cse(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cse)) {
            return false;
        }
        return ((cse) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder l = m0c.l("Node{", this.b, ", id=", this.a, ", hops=");
        l.append(this.c);
        l.append(", isNearby=");
        l.append(this.d);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        ucf.s(parcel, r);
    }
}
