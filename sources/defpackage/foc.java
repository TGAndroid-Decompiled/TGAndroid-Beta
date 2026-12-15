package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class foc extends c4 {
    public static final Parcelable.Creator<foc> CREATOR = new r37((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public foc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof foc)) {
            return false;
        }
        foc focVar = (foc) obj;
        if (this.a == focVar.a && ey5.a(this.b, focVar.b) && this.c == focVar.c) {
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 2, this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
