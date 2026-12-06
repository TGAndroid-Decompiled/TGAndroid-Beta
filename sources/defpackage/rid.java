package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class rid extends c4 {
    public static final Parcelable.Creator<rid> CREATOR = new yhd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public os d;
    public int e;
    public hnd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rid)) {
            return false;
        }
        rid ridVar = (rid) obj;
        if (this.a == ridVar.a && this.b == ridVar.b && this.c == ridVar.c && we1.d(this.d, ridVar.d) && this.e == ridVar.e) {
            hnd hndVar = this.f;
            if (we1.d(hndVar, hndVar) && this.h == ridVar.h) {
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
        int r = u6f.r(parcel, 20293);
        double d = this.a;
        u6f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u6f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        u6f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        u6f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        u6f.s(parcel, r);
    }
}
