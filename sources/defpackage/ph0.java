package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ph0 extends c4 {
    public static final Parcelable.Creator<ph0> CREATOR = new hbd((byte) 20);
    public final boolean a;
    public final String b;

    public ph0(String str, boolean z) {
        if (z) {
            t1f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ph0)) {
            return false;
        }
        ph0 ph0Var = (ph0) obj;
        if (this.a == ph0Var.a && o0f.a(this.b, ph0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.l(parcel, 2, this.b);
        u3f.s(parcel, r);
    }
}
