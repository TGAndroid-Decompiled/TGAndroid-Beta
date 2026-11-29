package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fi0 extends c4 {
    public static final Parcelable.Creator<fi0> CREATOR = new b9d((byte) 20);
    public final boolean a;
    public final String b;

    public fi0(String str, boolean z) {
        if (z) {
            hze.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi0)) {
            return false;
        }
        fi0 fi0Var = (fi0) obj;
        if (this.a == fi0Var.a && fye.a(this.b, fi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.l(parcel, 2, this.b);
        m1f.s(parcel, r);
    }
}
