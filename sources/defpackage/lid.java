package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class lid extends c4 {
    public static final Parcelable.Creator<lid> CREATOR = new shd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public js d;
    public int e;
    public cnd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lid)) {
            return false;
        }
        lid lidVar = (lid) obj;
        if (this.a == lidVar.a && this.b == lidVar.b && this.c == lidVar.c && re1.d(this.d, lidVar.d) && this.e == lidVar.e) {
            cnd cndVar = this.f;
            if (re1.d(cndVar, cndVar) && this.h == lidVar.h) {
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
        int r = q6f.r(parcel, 20293);
        double d = this.a;
        q6f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q6f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        q6f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        q6f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        q6f.s(parcel, r);
    }
}
