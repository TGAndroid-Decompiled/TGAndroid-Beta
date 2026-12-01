package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class ufd extends c4 {
    public static final Parcelable.Creator<ufd> CREATOR = new bfd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vr d;
    public int e;
    public jkd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ufd)) {
            return false;
        }
        ufd ufdVar = (ufd) obj;
        if (this.a == ufdVar.a && this.b == ufdVar.b && this.c == ufdVar.c && ee1.d(this.d, ufdVar.d) && this.e == ufdVar.e) {
            jkd jkdVar = this.f;
            if (ee1.d(jkdVar, jkdVar) && this.h == ufdVar.h) {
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
        int r = u3f.r(parcel, 20293);
        double d = this.a;
        u3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        u3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        u3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u3f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        u3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        u3f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        u3f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        u3f.s(parcel, r);
    }
}
