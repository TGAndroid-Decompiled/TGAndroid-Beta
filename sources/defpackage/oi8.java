package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class oi8 extends c4 {
    public static final Parcelable.Creator<oi8> CREATOR = new faf((byte) 7);
    public final int a;
    public final Float b;

    public oi8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        zkf.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi8)) {
            return false;
        }
        oi8 oi8Var = (oi8) obj;
        if (this.a == oi8Var.a && tjf.a(this.b, oi8Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.a + " length=" + this.b + "]";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.e(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
