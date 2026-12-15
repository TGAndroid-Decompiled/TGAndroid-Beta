package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rof extends c4 {
    public static final Parcelable.Creator<rof> CREATOR = new iff((byte) 19);
    public final long a;
    public final wpe b;
    public final wpe c;
    public final wpe d;

    public rof(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        z6f.h(bArr);
        wpe o = wpe.o(bArr.length, bArr);
        z6f.h(bArr2);
        wpe o2 = wpe.o(bArr2.length, bArr2);
        z6f.h(bArr3);
        wpe o3 = wpe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rof) {
            rof rofVar = (rof) obj;
            if (this.a == rofVar.a && x5f.a(this.b, rofVar.b) && x5f.a(this.c, rofVar.c) && x5f.a(this.d, rofVar.d)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9f.c(parcel, 2, this.b.p());
        c9f.c(parcel, 3, this.c.p());
        c9f.c(parcel, 4, this.d.p());
        c9f.s(parcel, r);
    }
}
