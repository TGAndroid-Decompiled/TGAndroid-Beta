package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class rbg extends c4 {
    public static final Parcelable.Creator<rbg> CREATOR = new zag((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public ht d;
    public int e;
    public egg f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rbg)) {
            return false;
        }
        rbg rbgVar = (rbg) obj;
        if (this.a == rbgVar.a && this.b == rbgVar.b && this.c == rbgVar.c && hf1.d(this.d, rbgVar.d) && this.e == rbgVar.e) {
            egg eggVar = this.f;
            if (hf1.d(eggVar, eggVar) && this.h == rbgVar.h) {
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
        int r = n0i.r(parcel, 20293);
        double d = this.a;
        n0i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        n0i.k(parcel, 5, this.d, i);
        int i3 = this.e;
        n0i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        n0i.k(parcel, 7, this.f, i);
        double d2 = this.h;
        n0i.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        n0i.s(parcel, r);
    }
}
