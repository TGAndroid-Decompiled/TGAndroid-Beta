package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class jld extends c4 {
    public static final Parcelable.Creator<jld> CREATOR = new qkd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vs d;
    public int e;
    public zpd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jld)) {
            return false;
        }
        jld jldVar = (jld) obj;
        if (this.a == jldVar.a && this.b == jldVar.b && this.c == jldVar.c && ef1.d(this.d, jldVar.d) && this.e == jldVar.e) {
            zpd zpdVar = this.f;
            if (ef1.d(zpdVar, zpdVar) && this.h == jldVar.h) {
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
        int r = q9f.r(parcel, 20293);
        double d = this.a;
        q9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q9f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        q9f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        q9f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        q9f.s(parcel, r);
    }
}
