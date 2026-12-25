package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class oh8 extends c4 {
    public static final Parcelable.Creator<oh8> CREATOR = new w8f((byte) 7);
    public final int a;
    public final Float b;

    public oh8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        rjf.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh8)) {
            return false;
        }
        oh8 oh8Var = (oh8) obj;
        if (this.a == oh8Var.a && lif.a(this.b, oh8Var.b)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.e(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
