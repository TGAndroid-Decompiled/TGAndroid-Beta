package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gve extends c4 {
    public static final Parcelable.Creator<gve> CREATOR = new eve((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public gve(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gve.class != obj.getClass()) {
            return false;
        }
        gve gveVar = (gve) obj;
        if (this.a == gveVar.a && this.b == gveVar.b && this.c.equals(gveVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return j10.k(ku2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.l(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
