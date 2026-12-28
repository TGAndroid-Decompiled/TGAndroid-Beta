package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j9f extends c4 {
    public static final Parcelable.Creator<j9f> CREATOR = new r37((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public j9f(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9f)) {
            return false;
        }
        j9f j9fVar = (j9f) obj;
        if (this.a == j9fVar.a && uy5.a(this.b, j9fVar.b) && this.c == j9fVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return du2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
