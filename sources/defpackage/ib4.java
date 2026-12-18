package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ib4 extends c4 {
    public static final Parcelable.Creator<ib4> CREATOR = new pzd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ib4) {
            ib4 ib4Var = (ib4) obj;
            if (ghf.a(this.a, ib4Var.a) && ghf.a(this.b, ib4Var.b)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
