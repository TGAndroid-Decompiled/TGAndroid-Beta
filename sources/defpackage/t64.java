package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class t64 extends c4 {
    public static final Parcelable.Creator<t64> CREATOR = new ujd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t64) {
            t64 t64Var = (t64) obj;
            if (r0f.a(this.a, t64Var.a) && r0f.a(this.b, t64Var.b)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.s(parcel, r);
    }
}
