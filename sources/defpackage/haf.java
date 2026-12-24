package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class haf extends c4 {
    public static final Parcelable.Creator<haf> CREATOR = new faf((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public haf(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || haf.class != obj.getClass()) {
            return false;
        }
        haf hafVar = (haf) obj;
        if (this.a == hafVar.a && this.b == hafVar.b && this.c.equals(hafVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return y50.k(ax2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.l(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
