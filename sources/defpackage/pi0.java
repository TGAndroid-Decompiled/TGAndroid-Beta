package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class pi0 extends c4 {
    public static final Parcelable.Creator<pi0> CREATOR = new fkd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public pi0(boolean z, byte[] bArr, String str) {
        if (z) {
            raf.h(bArr);
            raf.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi0)) {
            return false;
        }
        pi0 pi0Var = (pi0) obj;
        if (this.a == pi0Var.a && Arrays.equals(this.b, pi0Var.b) && Objects.equals(this.c, pi0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.c(parcel, 2, this.b);
        ucf.l(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
