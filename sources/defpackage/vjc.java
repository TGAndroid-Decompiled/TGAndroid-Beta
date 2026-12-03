package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vjc extends c4 {
    public static final Parcelable.Creator<vjc> CREATOR = new i17((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public vjc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vjc)) {
            return false;
        }
        vjc vjcVar = (vjc) obj;
        if (this.a == vjcVar.a && ov5.a(this.b, vjcVar.b) && this.c == vjcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return wt2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
