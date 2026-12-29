package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ej0 extends c4 {
    public static final Parcelable.Creator<ej0> CREATOR = new f7g((byte) 20);
    public final boolean a;
    public final String b;

    public ej0(String str, boolean z) {
        if (z) {
            ryh.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej0)) {
            return false;
        }
        ej0 ej0Var = (ej0) obj;
        if (this.a == ej0Var.a && kxh.a(this.b, ej0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.l(parcel, 2, this.b);
        n0i.s(parcel, r);
    }
}
