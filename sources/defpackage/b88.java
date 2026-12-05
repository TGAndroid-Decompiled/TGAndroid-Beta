package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class b88 extends c4 {
    public static final Parcelable.Creator<b88> CREATOR = new oue((byte) 7);
    public final int a;
    public final Float b;

    public b88(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        n4f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b88)) {
            return false;
        }
        b88 b88Var = (b88) obj;
        if (this.a == b88Var.a && k3f.a(this.b, b88Var.b)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.e(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
