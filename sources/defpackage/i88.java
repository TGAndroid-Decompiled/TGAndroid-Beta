package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class i88 extends c4 {
    public static final Parcelable.Creator<i88> CREATOR = new tue((byte) 7);
    public final int a;
    public final Float b;

    public i88(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        r4f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i88)) {
            return false;
        }
        i88 i88Var = (i88) obj;
        if (this.a == i88Var.a && o3f.a(this.b, i88Var.b)) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.e(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
