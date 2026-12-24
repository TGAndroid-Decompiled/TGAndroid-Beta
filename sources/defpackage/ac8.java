package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class ac8 extends c4 {
    public static final Parcelable.Creator<ac8> CREATOR = new t0f((byte) 7);
    public final int a;
    public final Float b;

    public ac8(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        raf.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac8)) {
            return false;
        }
        ac8 ac8Var = (ac8) obj;
        if (this.a == ac8Var.a && o9f.a(this.b, ac8Var.b)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.e(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
