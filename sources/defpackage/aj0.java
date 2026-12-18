package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aj0 extends c4 {
    public static final Parcelable.Creator<aj0> CREATOR = new ird((byte) 20);
    public final boolean a;
    public final String b;

    public aj0(String str, boolean z) {
        if (z) {
            mif.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj0)) {
            return false;
        }
        aj0 aj0Var = (aj0) obj;
        if (this.a == aj0Var.a && ghf.a(this.b, aj0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.l(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
