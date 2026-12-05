package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class ei0 extends c4 {
    public static final Parcelable.Creator<ei0> CREATOR = new ydd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public ei0(boolean z, byte[] bArr, String str) {
        if (z) {
            n4f.h(bArr);
            n4f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei0)) {
            return false;
        }
        ei0 ei0Var = (ei0) obj;
        if (this.a == ei0Var.a && Arrays.equals(this.b, ei0Var.b) && Objects.equals(this.c, ei0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.c(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
