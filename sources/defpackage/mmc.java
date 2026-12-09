package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mmc extends c4 {
    public static final Parcelable.Creator<mmc> CREATOR = new e37((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public mmc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mmc)) {
            return false;
        }
        mmc mmcVar = (mmc) obj;
        if (this.a == mmcVar.a && hx5.a(this.b, mmcVar.b) && this.c == mmcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return lu2.i(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
