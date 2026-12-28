package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class fj0 extends c4 {
    public static final Parcelable.Creator<fj0> CREATOR = new l3g((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public fj0(boolean z, byte[] bArr, String str) {
        if (z) {
            dvh.h(bArr);
            dvh.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj0)) {
            return false;
        }
        fj0 fj0Var = (fj0) obj;
        if (this.a == fj0Var.a && Arrays.equals(this.b, fj0Var.b) && Objects.equals(this.c, fj0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.c(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
