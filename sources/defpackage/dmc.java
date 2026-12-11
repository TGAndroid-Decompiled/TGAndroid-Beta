package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dmc extends c4 {
    public static final Parcelable.Creator<dmc> CREATOR = new s27((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public dmc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dmc)) {
            return false;
        }
        dmc dmcVar = (dmc) obj;
        if (this.a == dmcVar.a && fx5.a(this.b, dmcVar.b) && this.c == dmcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ku2.i(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.l(parcel, 2, this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
