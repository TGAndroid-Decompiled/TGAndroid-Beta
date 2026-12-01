package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class qh0 extends c4 {
    public static final Parcelable.Creator<qh0> CREATOR = new hbd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public qh0(boolean z, byte[] bArr, String str) {
        if (z) {
            t1f.h(bArr);
            t1f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh0)) {
            return false;
        }
        qh0 qh0Var = (qh0) obj;
        if (this.a == qh0Var.a && Arrays.equals(this.b, qh0Var.b) && Objects.equals(this.c, qh0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.c(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        u3f.s(parcel, r);
    }
}
