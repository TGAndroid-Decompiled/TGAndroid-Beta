package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s64 extends e4 {
    public static final Parcelable.Creator<s64> CREATOR = new bng((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s64) {
            s64 s64Var = (s64) obj;
            if (t5i.a(this.a, s64Var.a) && t5i.a(this.b, s64Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
