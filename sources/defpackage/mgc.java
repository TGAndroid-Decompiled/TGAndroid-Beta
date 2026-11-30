package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mgc extends c4 {
    public static final Parcelable.Creator<mgc> CREATOR = new qy6((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public mgc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgc)) {
            return false;
        }
        mgc mgcVar = (mgc) obj;
        if (this.a == mgcVar.a && us5.a(this.b, mgcVar.b) && this.c == mgcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ks2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
