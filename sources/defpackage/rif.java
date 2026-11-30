package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rif extends c4 {
    public static final Parcelable.Creator<rif> CREATOR = new i9f((byte) 19);
    public final long a;
    public final wje b;
    public final wje c;
    public final wje d;

    public rif(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        r0f.h(bArr);
        wje o = wje.o(bArr.length, bArr);
        r0f.h(bArr2);
        wje o2 = wje.o(bArr2.length, bArr2);
        r0f.h(bArr3);
        wje o3 = wje.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rif) {
            rif rifVar = (rif) obj;
            if (this.a == rifVar.a && nze.a(this.b, rifVar.b) && nze.a(this.c, rifVar.c) && nze.a(this.d, rifVar.d)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u2f.c(parcel, 2, this.b.p());
        u2f.c(parcel, 3, this.c.p());
        u2f.c(parcel, 4, this.d.p());
        u2f.s(parcel, r);
    }
}
