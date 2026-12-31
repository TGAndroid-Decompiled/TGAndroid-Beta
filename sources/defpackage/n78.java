package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class n78 extends e4 {
    public static final Parcelable.Creator<n78> CREATOR = new avh((byte) 7);
    public final int a;
    public final Float b;

    public n78(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        z6i.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n78)) {
            return false;
        }
        n78 n78Var = (n78) obj;
        if (this.a == n78Var.a && t5i.a(this.b, n78Var.b)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.e(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
