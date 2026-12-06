package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class ji0 extends c4 {
    public static final Parcelable.Creator<ji0> CREATOR = new eed((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public ji0(boolean z, byte[] bArr, String str) {
        if (z) {
            r4f.h(bArr);
            r4f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji0)) {
            return false;
        }
        ji0 ji0Var = (ji0) obj;
        if (this.a == ji0Var.a && Arrays.equals(this.b, ji0Var.b) && Objects.equals(this.c, ji0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.c(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
