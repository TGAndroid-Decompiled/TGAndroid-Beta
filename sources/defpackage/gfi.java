package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gfi extends c4 {
    public static final Parcelable.Creator<gfi> CREATOR = new w5i((byte) 19);
    public final long a;
    public final lgh b;
    public final lgh c;
    public final lgh d;

    public gfi(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        ryh.h(bArr);
        lgh o = lgh.o(bArr.length, bArr);
        ryh.h(bArr2);
        lgh o2 = lgh.o(bArr2.length, bArr2);
        ryh.h(bArr3);
        lgh o3 = lgh.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gfi) {
            gfi gfiVar = (gfi) obj;
            if (this.a == gfiVar.a && kxh.a(this.b, gfiVar.b) && kxh.a(this.c, gfiVar.c) && kxh.a(this.d, gfiVar.d)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        n0i.c(parcel, 2, this.b.p());
        n0i.c(parcel, 3, this.c.p());
        n0i.c(parcel, 4, this.d.p());
        n0i.s(parcel, r);
    }
}
