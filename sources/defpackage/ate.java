package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ate extends c4 {
    public static final Parcelable.Creator<ate> CREATOR = new yse((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public ate(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ate.class != obj.getClass()) {
            return false;
        }
        ate ateVar = (ate) obj;
        if (this.a == ateVar.a && this.b == ateVar.b && this.c.equals(ateVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return z00.k(wt2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.l(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
