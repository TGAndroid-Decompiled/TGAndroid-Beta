package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class cjd extends c4 {
    public static final Parcelable.Creator<cjd> CREATOR = new jid((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public us d;
    public int e;
    public tnd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cjd)) {
            return false;
        }
        cjd cjdVar = (cjd) obj;
        if (this.a == cjdVar.a && this.b == cjdVar.b && this.c == cjdVar.c && af1.d(this.d, cjdVar.d) && this.e == cjdVar.e) {
            tnd tndVar = this.f;
            if (af1.d(tndVar, tndVar) && this.h == cjdVar.h) {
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
        int r = i7f.r(parcel, 20293);
        double d = this.a;
        i7f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        i7f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        i7f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        i7f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        i7f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        i7f.s(parcel, r);
    }
}
