package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ujh extends c4 {
    public static final Parcelable.Creator<ujh> CREATOR = new sjh((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public ujh(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ujh.class != obj.getClass()) {
            return false;
        }
        ujh ujhVar = (ujh) obj;
        if (this.a == ujhVar.a && this.b == ujhVar.b && this.c.equals(ujhVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return h50.k(du2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.l(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
