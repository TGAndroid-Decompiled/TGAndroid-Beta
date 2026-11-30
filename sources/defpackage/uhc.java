package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uhc extends c4 {
    public static final Parcelable.Creator<uhc> CREATOR = new rz6((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public uhc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uhc)) {
            return false;
        }
        uhc uhcVar = (uhc) obj;
        if (this.a == uhcVar.a && xt5.a(this.b, uhcVar.b) && this.c == uhcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ls2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
