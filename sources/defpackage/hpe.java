package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hpe extends c4 {
    public static final Parcelable.Creator<hpe> CREATOR = new fpe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public hpe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hpe.class != obj.getClass()) {
            return false;
        }
        hpe hpeVar = (hpe) obj;
        if (this.a == hpeVar.a && this.b == hpeVar.b && this.c.equals(hpeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return b00.k(ks2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.l(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
