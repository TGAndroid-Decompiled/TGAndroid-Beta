package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class di0 extends c4 {
    public static final Parcelable.Creator<di0> CREATOR = new kcd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public di0(boolean z, byte[] bArr, String str) {
        if (z) {
            v2f.h(bArr);
            v2f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di0)) {
            return false;
        }
        di0 di0Var = (di0) obj;
        if (this.a == di0Var.a && Arrays.equals(this.b, di0Var.b) && Objects.equals(this.c, di0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.c(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
