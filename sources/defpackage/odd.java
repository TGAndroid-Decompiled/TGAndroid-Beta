package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class odd extends c4 {
    public static final Parcelable.Creator<odd> CREATOR = new vcd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public ws d;
    public int e;
    public did f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof odd)) {
            return false;
        }
        odd oddVar = (odd) obj;
        if (this.a == oddVar.a && this.b == oddVar.b && this.c == oddVar.c && re1.d(this.d, oddVar.d) && this.e == oddVar.e) {
            did didVar = this.f;
            if (re1.d(didVar, didVar) && this.h == oddVar.h) {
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
        int r = m1f.r(parcel, 20293);
        double d = this.a;
        m1f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m1f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        m1f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        m1f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        m1f.s(parcel, r);
    }
}
