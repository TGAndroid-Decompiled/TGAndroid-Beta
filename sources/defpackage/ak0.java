package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ak0 extends c4 {
    public static final Parcelable.Creator<ak0> CREATOR = new vtd((byte) 20);
    public final boolean a;
    public final String b;

    public ak0(String str, boolean z) {
        if (z) {
            zkf.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak0)) {
            return false;
        }
        ak0 ak0Var = (ak0) obj;
        if (this.a == ak0Var.a && tjf.a(this.b, ak0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.l(parcel, 2, this.b);
        umf.s(parcel, r);
    }
}
