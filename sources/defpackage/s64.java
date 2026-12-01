package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s64 extends c4 {
    public static final Parcelable.Creator<s64> CREATOR = new rjd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s64) {
            s64 s64Var = (s64) obj;
            if (o0f.a(this.a, s64Var.a) && o0f.a(this.b, s64Var.b)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.s(parcel, r);
    }
}
