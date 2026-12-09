package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class n98 extends c4 {
    public static final Parcelable.Creator<n98> CREATOR = new mve((byte) 7);
    public final int a;
    public final Float b;

    public n98(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        o5f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n98)) {
            return false;
        }
        n98 n98Var = (n98) obj;
        if (this.a == n98Var.a && m4f.a(this.b, n98Var.b)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.e(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
