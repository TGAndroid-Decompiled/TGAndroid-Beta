package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class a48 extends c4 {
    public static final Parcelable.Creator<a48> CREATOR = new rpe((byte) 7);
    public final int a;
    public final Float b;

    public a48(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        hze.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a48)) {
            return false;
        }
        a48 a48Var = (a48) obj;
        if (this.a == a48Var.a && fye.a(this.b, a48Var.b)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.e(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
