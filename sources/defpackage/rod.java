package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class rod extends c4 {
    public static final Parcelable.Creator<rod> CREATOR = new ynd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vs d;
    public int e;
    public htd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rod)) {
            return false;
        }
        rod rodVar = (rod) obj;
        if (this.a == rodVar.a && this.b == rodVar.b && this.c == rodVar.c && af1.d(this.d, rodVar.d) && this.e == rodVar.e) {
            htd htdVar = this.f;
            if (af1.d(htdVar, htdVar) && this.h == rodVar.h) {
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
        int r = ucf.r(parcel, 20293);
        double d = this.a;
        ucf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        ucf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        ucf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        ucf.k(parcel, 5, this.d, i);
        int i3 = this.e;
        ucf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        ucf.k(parcel, 7, this.f, i);
        double d2 = this.h;
        ucf.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        ucf.s(parcel, r);
    }
}
