package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class ja8 extends c4 {
    public static final Parcelable.Creator<ja8> CREATOR = new jxe((byte) 7);
    public final int a;
    public final Float b;

    public ja8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        l7f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja8)) {
            return false;
        }
        ja8 ja8Var = (ja8) obj;
        if (this.a == ja8Var.a && j6f.a(this.b, ja8Var.b)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.e(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
