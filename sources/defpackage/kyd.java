package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class kyd extends c4 {
    public static final Parcelable.Creator<kyd> CREATOR = new sxd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public xt d;
    public int e;
    public v2e f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kyd)) {
            return false;
        }
        kyd kydVar = (kyd) obj;
        if (this.a == kydVar.a && this.b == kydVar.b && this.c == kydVar.c && vg1.d(this.d, kydVar.d) && this.e == kydVar.e) {
            v2e v2eVar = this.f;
            if (vg1.d(v2eVar, v2eVar) && this.h == kydVar.h) {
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
        int r = umf.r(parcel, 20293);
        double d = this.a;
        umf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        umf.k(parcel, 5, this.d, i);
        int i3 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        umf.k(parcel, 7, this.f, i);
        double d2 = this.h;
        umf.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        umf.s(parcel, r);
    }
}
