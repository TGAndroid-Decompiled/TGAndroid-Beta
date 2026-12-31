package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rmi extends e4 {
    public static final Parcelable.Creator<rmi> CREATOR = new kdi((byte) 19);
    public final long a;
    public final znh b;
    public final znh c;
    public final znh d;

    public rmi(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        z6i.h(bArr);
        znh o = znh.o(bArr.length, bArr);
        z6i.h(bArr2);
        znh o2 = znh.o(bArr2.length, bArr2);
        z6i.h(bArr3);
        znh o3 = znh.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rmi) {
            rmi rmiVar = (rmi) obj;
            if (this.a == rmiVar.a && t5i.a(this.b, rmiVar.b) && t5i.a(this.c, rmiVar.c) && t5i.a(this.d, rmiVar.d)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o8i.c(parcel, 2, this.b.p());
        o8i.c(parcel, 3, this.c.p());
        o8i.c(parcel, 4, this.d.p());
        o8i.s(parcel, r);
    }
}
