package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sag extends c4 {
    public static final Parcelable.Creator<sag> CREATOR = new mag((byte) 12);
    public final kmg a;
    public final kmg b;

    public sag(kmg kmgVar, kmg kmgVar2) {
        this.a = kmgVar;
        this.b = kmgVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sag) {
            sag sagVar = (sag) obj;
            if (a3h.a(this.a, sagVar.a) && a3h.a(this.b, sagVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = g6h.r(parcel, 20293);
        byte[] bArr = null;
        kmg kmgVar = this.a;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        g6h.c(parcel, 1, p);
        kmg kmgVar2 = this.b;
        if (kmgVar2 != null) {
            bArr = kmgVar2.p();
        }
        g6h.c(parcel, 2, bArr);
        g6h.s(parcel, r);
    }
}
