package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class dc8 extends c4 {
    public static final Parcelable.Creator<dc8> CREATOR = new mnh((byte) 7);
    public final int a;
    public final Float b;

    public dc8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        ryh.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc8)) {
            return false;
        }
        dc8 dc8Var = (dc8) obj;
        if (this.a == dc8Var.a && kxh.a(this.b, dc8Var.b)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.e(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
