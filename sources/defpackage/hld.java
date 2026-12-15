package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class hld extends c4 {
    public static final Parcelable.Creator<hld> CREATOR = new okd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vs d;
    public int e;
    public xpd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hld)) {
            return false;
        }
        hld hldVar = (hld) obj;
        if (this.a == hldVar.a && this.b == hldVar.b && this.c == hldVar.c && ef1.d(this.d, hldVar.d) && this.e == hldVar.e) {
            xpd xpdVar = this.f;
            if (ef1.d(xpdVar, xpdVar) && this.h == hldVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Double.valueOf(this.h)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.a));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        double d = this.a;
        o9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        o9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o9f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        o9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        o9f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        o9f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        o9f.s(parcel, r);
    }
}
