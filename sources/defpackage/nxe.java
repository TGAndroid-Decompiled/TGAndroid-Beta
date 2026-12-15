package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nxe extends c4 {
    public static final Parcelable.Creator<nxe> CREATOR = new lxe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public nxe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nxe.class != obj.getClass()) {
            return false;
        }
        nxe nxeVar = (nxe) obj;
        if (this.a == nxeVar.a && this.b == nxeVar.b && this.c.equals(nxeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return o40.l(zu2.n("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.l(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
