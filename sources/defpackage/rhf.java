package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class rhf extends c4 {
    public static final Parcelable.Creator<rhf> CREATOR = new zgf((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vt d;
    public int e;
    public cmf f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rhf)) {
            return false;
        }
        rhf rhfVar = (rhf) obj;
        if (this.a == rhfVar.a && this.b == rhfVar.b && this.c == rhfVar.c && pg1.d(this.d, rhfVar.d) && this.e == rhfVar.e) {
            cmf cmfVar = this.f;
            if (pg1.d(cmfVar, cmfVar) && this.h == rhfVar.h) {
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
        int r = g6h.r(parcel, 20293);
        double d = this.a;
        g6h.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        g6h.k(parcel, 5, this.d, i);
        int i3 = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeInt(i3);
        g6h.k(parcel, 7, this.f, i);
        double d2 = this.h;
        g6h.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        g6h.s(parcel, r);
    }
}
