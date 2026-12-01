package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class a68 extends c4 {
    public static final Parcelable.Creator<a68> CREATOR = new zre((byte) 7);
    public final int a;
    public final Float b;

    public a68(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        w1f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a68)) {
            return false;
        }
        a68 a68Var = (a68) obj;
        if (this.a == a68Var.a && r0f.a(this.b, a68Var.b)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.e(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
