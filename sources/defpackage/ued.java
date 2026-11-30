package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class ued extends c4 {
    public static final Parcelable.Creator<ued> CREATOR = new bed((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public wr d;
    public int e;
    public jjd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ued)) {
            return false;
        }
        ued uedVar = (ued) obj;
        if (this.a == uedVar.a && this.b == uedVar.b && this.c == uedVar.c && sd1.d(this.d, uedVar.d) && this.e == uedVar.e) {
            jjd jjdVar = this.f;
            if (sd1.d(jjdVar, jjdVar) && this.h == uedVar.h) {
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
        int r = u2f.r(parcel, 20293);
        double d = this.a;
        u2f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u2f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        u2f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        u2f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        u2f.s(parcel, r);
    }
}
