package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class di0 extends c4 {
    public static final Parcelable.Creator<di0> CREATOR = new jcd((byte) 20);
    public final boolean a;
    public final String b;

    public di0(String str, boolean z) {
        if (z) {
            u2f.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di0)) {
            return false;
        }
        di0 di0Var = (di0) obj;
        if (this.a == di0Var.a && p1f.a(this.b, di0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.l(parcel, 2, this.b);
        v4f.s(parcel, r);
    }
}
