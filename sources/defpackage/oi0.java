package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class oi0 extends c4 {
    public static final Parcelable.Creator<oi0> CREATOR = new xed((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public oi0(boolean z, byte[] bArr, String str) {
        if (z) {
            o5f.h(bArr);
            o5f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi0)) {
            return false;
        }
        oi0 oi0Var = (oi0) obj;
        if (this.a == oi0Var.a && Arrays.equals(this.b, oi0Var.b) && Objects.equals(this.c, oi0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.c(parcel, 2, this.b);
        r7f.l(parcel, 3, this.c);
        r7f.s(parcel, r);
    }
}
