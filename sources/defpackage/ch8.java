package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class ch8 extends c4 {
    public static final Parcelable.Creator<ch8> CREATOR = new s7f((byte) 7);
    public final int a;
    public final Float b;

    public ch8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        mif.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch8)) {
            return false;
        }
        ch8 ch8Var = (ch8) obj;
        if (this.a == ch8Var.a && ghf.a(this.b, ch8Var.b)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.e(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
