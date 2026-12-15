package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ioc extends c4 {
    public static final Parcelable.Creator<ioc> CREATOR = new t37((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public ioc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ioc)) {
            return false;
        }
        ioc iocVar = (ioc) obj;
        if (this.a == iocVar.a && gy5.a(this.b, iocVar.b) && this.c == iocVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return zu2.h(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
