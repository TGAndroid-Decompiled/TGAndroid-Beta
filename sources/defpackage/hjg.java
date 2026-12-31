package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class hjg extends e4 {
    public static final Parcelable.Creator<hjg> CREATOR = new pig((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public kt d;
    public int e;
    public tng f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hjg)) {
            return false;
        }
        hjg hjgVar = (hjg) obj;
        if (this.a == hjgVar.a && this.b == hjgVar.b && this.c == hjgVar.c && se1.d(this.d, hjgVar.d) && this.e == hjgVar.e) {
            tng tngVar = this.f;
            if (se1.d(tngVar, tngVar) && this.h == hjgVar.h) {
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
        int r = o8i.r(parcel, 20293);
        double d = this.a;
        o8i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o8i.k(parcel, 5, this.d, i);
        int i3 = this.e;
        o8i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        o8i.k(parcel, 7, this.f, i);
        double d2 = this.h;
        o8i.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        o8i.s(parcel, r);
    }
}
