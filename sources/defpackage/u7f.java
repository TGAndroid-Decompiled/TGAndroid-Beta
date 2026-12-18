package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u7f extends c4 {
    public static final Parcelable.Creator<u7f> CREATOR = new s7f((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public u7f(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u7f.class != obj.getClass()) {
            return false;
        }
        u7f u7fVar = (u7f) obj;
        if (this.a == u7fVar.a && this.b == u7fVar.b && this.c.equals(u7fVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return y40.k(xv2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.l(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
