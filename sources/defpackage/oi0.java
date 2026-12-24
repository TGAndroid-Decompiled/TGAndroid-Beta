package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class oi0 extends c4 {
    public static final Parcelable.Creator<oi0> CREATOR = new fkd((byte) 20);
    public final boolean a;
    public final String b;

    public oi0(String str, boolean z) {
        if (z) {
            saf.h(str);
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
        if (this.a == oi0Var.a && p9f.a(this.b, oi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.l(parcel, 2, this.b);
        vcf.s(parcel, r);
    }
}
