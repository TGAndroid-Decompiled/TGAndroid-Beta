package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ni0 extends c4 {
    public static final Parcelable.Creator<ni0> CREATOR = new xed((byte) 20);
    public final boolean a;
    public final String b;

    public ni0(String str, boolean z) {
        if (z) {
            o5f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni0)) {
            return false;
        }
        ni0 ni0Var = (ni0) obj;
        if (this.a == ni0Var.a && m4f.a(this.b, ni0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.l(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
