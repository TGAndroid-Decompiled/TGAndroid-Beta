package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jxe extends c4 {
    public static final Parcelable.Creator<jxe> CREATOR = new hxe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public jxe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jxe.class != obj.getClass()) {
            return false;
        }
        jxe jxeVar = (jxe) obj;
        if (this.a == jxeVar.a && this.b == jxeVar.b && this.c.equals(jxeVar.c)) {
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
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.l(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
