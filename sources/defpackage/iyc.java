package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iyc extends c4 {
    public static final Parcelable.Creator<iyc> CREATOR = new ha7((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public iyc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iyc)) {
            return false;
        }
        iyc iycVar = (iyc) obj;
        if (this.a == iycVar.a && n46.a(this.b, iycVar.b) && this.c == iycVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return yw2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
