package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class elh extends c4 {
    public static final Parcelable.Creator<elh> CREATOR = new vbh((byte) 19);
    public final long a;
    public final kmg b;
    public final kmg c;
    public final kmg d;

    public elh(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        g4h.h(bArr);
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(bArr2);
        kmg o2 = kmg.o(bArr2.length, bArr2);
        g4h.h(bArr3);
        kmg o3 = kmg.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof elh) {
            elh elhVar = (elh) obj;
            if (this.a == elhVar.a && a3h.a(this.b, elhVar.b) && a3h.a(this.c, elhVar.c) && a3h.a(this.d, elhVar.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        g6h.c(parcel, 2, this.b.p());
        g6h.c(parcel, 3, this.c.p());
        g6h.c(parcel, 4, this.d.p());
        g6h.s(parcel, r);
    }
}
