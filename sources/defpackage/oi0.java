package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class oi0 extends c4 {
    public static final Parcelable.Creator<oi0> CREATOR = new qed((byte) 20);
    public final boolean a;
    public final String b;

    public oi0(String str, boolean z) {
        if (z) {
            f5f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi0)) {
            return false;
        }
        oi0 oi0Var = (oi0) obj;
        if (this.a == oi0Var.a && d4f.a(this.b, oi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.l(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
