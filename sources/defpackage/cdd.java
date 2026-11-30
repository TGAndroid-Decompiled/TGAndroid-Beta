package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class cdd extends c4 {
    public static final Parcelable.Creator<cdd> CREATOR = new jcd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public wr d;
    public int e;
    public rhd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cdd)) {
            return false;
        }
        cdd cddVar = (cdd) obj;
        if (this.a == cddVar.a && this.b == cddVar.b && this.c == cddVar.c && sd1.d(this.d, cddVar.d) && this.e == cddVar.e) {
            rhd rhdVar = this.f;
            if (sd1.d(rhdVar, rhdVar) && this.h == cddVar.h) {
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
        int r = a1f.r(parcel, 20293);
        double d = this.a;
        a1f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        a1f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        a1f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        a1f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        a1f.s(parcel, r);
    }
}
