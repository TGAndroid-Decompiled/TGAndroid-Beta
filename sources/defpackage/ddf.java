package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ddf extends c4 {
    public static final Parcelable.Creator<ddf> CREATOR = new y47((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public ddf(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ddf)) {
            return false;
        }
        ddf ddfVar = (ddf) obj;
        if (this.a == ddfVar.a && vy5.a(this.b, ddfVar.b) && this.c == ddfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return eu2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
