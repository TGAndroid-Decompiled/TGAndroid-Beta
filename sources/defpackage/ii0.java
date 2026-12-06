package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ii0 extends c4 {
    public static final Parcelable.Creator<ii0> CREATOR = new eed((byte) 20);
    public final boolean a;
    public final String b;

    public ii0(String str, boolean z) {
        if (z) {
            r4f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) obj;
        if (this.a == ii0Var.a && o3f.a(this.b, ii0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.l(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
