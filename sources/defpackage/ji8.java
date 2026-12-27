package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class ji8 extends c4 {
    public static final Parcelable.Creator<ji8> CREATOR = new ltg((byte) 7);
    public final int a;
    public final Float b;

    public ji8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        g4h.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji8)) {
            return false;
        }
        ji8 ji8Var = (ji8) obj;
        if (this.a == ji8Var.a && a3h.a(this.b, ji8Var.b)) {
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
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.e(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
