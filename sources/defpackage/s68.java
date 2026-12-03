package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class s68 extends c4 {
    public static final Parcelable.Creator<s68> CREATOR = new yse((byte) 7);
    public final int a;
    public final Float b;

    public s68(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        u2f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s68)) {
            return false;
        }
        s68 s68Var = (s68) obj;
        if (this.a == s68Var.a && p1f.a(this.b, s68Var.b)) {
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
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.e(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
