package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ci0 extends c4 {
    public static final Parcelable.Creator<ci0> CREATOR = new kcd((byte) 20);
    public final boolean a;
    public final String b;

    public ci0(String str, boolean z) {
        if (z) {
            v2f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci0)) {
            return false;
        }
        ci0 ci0Var = (ci0) obj;
        if (this.a == ci0Var.a && q1f.a(this.b, ci0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.l(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
