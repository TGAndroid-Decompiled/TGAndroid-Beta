package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class fld extends c4 {
    public static final Parcelable.Creator<fld> CREATOR = new mkd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vs d;
    public int e;
    public vpd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fld)) {
            return false;
        }
        fld fldVar = (fld) obj;
        if (this.a == fldVar.a && this.b == fldVar.b && this.c == fldVar.c && ef1.d(this.d, fldVar.d) && this.e == fldVar.e) {
            vpd vpdVar = this.f;
            if (ef1.d(vpdVar, vpdVar) && this.h == fldVar.h) {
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
        int r = m9f.r(parcel, 20293);
        double d = this.a;
        m9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        m9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m9f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        m9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        m9f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        m9f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        m9f.s(parcel, r);
    }
}
