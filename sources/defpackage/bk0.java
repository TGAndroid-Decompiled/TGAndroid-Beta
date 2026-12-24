package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class bk0 extends c4 {
    public static final Parcelable.Creator<bk0> CREATOR = new vtd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public bk0(boolean z, byte[] bArr, String str) {
        if (z) {
            zkf.h(bArr);
            zkf.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk0)) {
            return false;
        }
        bk0 bk0Var = (bk0) obj;
        if (this.a == bk0Var.a && Arrays.equals(this.b, bk0Var.b) && Objects.equals(this.c, bk0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.c(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
