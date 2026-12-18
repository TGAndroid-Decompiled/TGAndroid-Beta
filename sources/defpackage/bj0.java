package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class bj0 extends c4 {
    public static final Parcelable.Creator<bj0> CREATOR = new ird((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public bj0(boolean z, byte[] bArr, String str) {
        if (z) {
            mif.h(bArr);
            mif.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj0)) {
            return false;
        }
        bj0 bj0Var = (bj0) obj;
        if (this.a == bj0Var.a && Arrays.equals(this.b, bj0Var.b) && Objects.equals(this.c, bj0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.c(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
