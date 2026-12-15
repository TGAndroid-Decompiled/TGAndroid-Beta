package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class fa8 extends c4 {
    public static final Parcelable.Creator<fa8> CREATOR = new xwe((byte) 7);
    public final int a;
    public final Float b;

    public fa8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        z6f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa8)) {
            return false;
        }
        fa8 fa8Var = (fa8) obj;
        if (this.a == fa8Var.a && x5f.a(this.b, fa8Var.b)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.e(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
