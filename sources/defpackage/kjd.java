package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class kjd extends c4 {
    public static final Parcelable.Creator<kjd> CREATOR = new rid((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public us d;
    public int e;
    public aod f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kjd)) {
            return false;
        }
        kjd kjdVar = (kjd) obj;
        if (this.a == kjdVar.a && this.b == kjdVar.b && this.c == kjdVar.c && bf1.d(this.d, kjdVar.d) && this.e == kjdVar.e) {
            aod aodVar = this.f;
            if (bf1.d(aodVar, aodVar) && this.h == kjdVar.h) {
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
        int r = r7f.r(parcel, 20293);
        double d = this.a;
        r7f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        r7f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        r7f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        r7f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        r7f.s(parcel, r);
    }
}
