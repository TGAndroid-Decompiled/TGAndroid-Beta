package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tpe extends c4 {
    public static final Parcelable.Creator<tpe> CREATOR = new rpe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public tpe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tpe.class != obj.getClass()) {
            return false;
        }
        tpe tpeVar = (tpe) obj;
        if (this.a == tpeVar.a && this.b == tpeVar.b && this.c.equals(tpeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return b10.k(ht2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.l(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
