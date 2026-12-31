package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cvh extends e4 {
    public static final Parcelable.Creator<cvh> CREATOR = new avh((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public cvh(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cvh.class != obj.getClass()) {
            return false;
        }
        cvh cvhVar = (cvh) obj;
        if (this.a == cvhVar.a && this.b == cvhVar.b && this.c.equals(cvhVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return c50.k(os2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.l(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
