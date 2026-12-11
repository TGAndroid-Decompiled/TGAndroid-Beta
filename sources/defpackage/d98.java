package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class d98 extends c4 {
    public static final Parcelable.Creator<d98> CREATOR = new eve((byte) 7);
    public final int a;
    public final Float b;

    public d98(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        f5f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d98)) {
            return false;
        }
        d98 d98Var = (d98) obj;
        if (this.a == d98Var.a && d4f.a(this.b, d98Var.b)) {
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
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.e(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
