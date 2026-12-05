package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class llc extends c4 {
    public static final Parcelable.Creator<llc> CREATOR = new u17((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public llc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof llc)) {
            return false;
        }
        llc llcVar = (llc) obj;
        if (this.a == llcVar.a && yv5.a(this.b, llcVar.b) && this.c == llcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return zt2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
