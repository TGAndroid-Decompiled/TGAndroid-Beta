package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class onh extends c4 {
    public static final Parcelable.Creator<onh> CREATOR = new mnh((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public onh(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || onh.class != obj.getClass()) {
            return false;
        }
        onh onhVar = (onh) obj;
        if (this.a == onhVar.a && this.b == onhVar.b && this.c.equals(onhVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return h50.k(eu2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.l(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
