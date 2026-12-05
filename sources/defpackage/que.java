package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class que extends c4 {
    public static final Parcelable.Creator<que> CREATOR = new oue((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public que(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || que.class != obj.getClass()) {
            return false;
        }
        que queVar = (que) obj;
        if (this.a == queVar.a && this.b == queVar.b && this.c.equals(queVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return a10.k(zt2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.l(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
