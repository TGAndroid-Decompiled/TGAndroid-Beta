package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tzc extends c4 {
    public static final Parcelable.Creator<tzc> CREATOR = new wa7((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public tzc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzc)) {
            return false;
        }
        tzc tzcVar = (tzc) obj;
        if (this.a == tzcVar.a && q46.a(this.b, tzcVar.b) && this.c == tzcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ax2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
