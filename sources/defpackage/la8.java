package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class la8 extends c4 {
    public static final Parcelable.Creator<la8> CREATOR = new sjh((byte) 7);
    public final int a;
    public final Float b;

    public la8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        dvh.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la8)) {
            return false;
        }
        la8 la8Var = (la8) obj;
        if (this.a == la8Var.a && tth.a(this.b, la8Var.b)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.e(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
