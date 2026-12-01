package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bse extends c4 {
    public static final Parcelable.Creator<bse> CREATOR = new zre((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public bse(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bse.class != obj.getClass()) {
            return false;
        }
        bse bseVar = (bse) obj;
        if (this.a == bseVar.a && this.b == bseVar.b && this.c.equals(bseVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return m00.k(et2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.l(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
