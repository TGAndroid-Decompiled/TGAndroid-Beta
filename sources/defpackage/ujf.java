package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ujf extends c4 {
    public static final Parcelable.Creator<ujf> CREATOR = new laf((byte) 19);
    public final long a;
    public final zke b;
    public final zke c;
    public final zke d;

    public ujf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        x1f.h(bArr);
        zke o = zke.o(bArr.length, bArr);
        x1f.h(bArr2);
        zke o2 = zke.o(bArr2.length, bArr2);
        x1f.h(bArr3);
        zke o3 = zke.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ujf) {
            ujf ujfVar = (ujf) obj;
            if (this.a == ujfVar.a && s0f.a(this.b, ujfVar.b) && s0f.a(this.c, ujfVar.c) && s0f.a(this.d, ujfVar.d)) {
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
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        y3f.c(parcel, 2, this.b.p());
        y3f.c(parcel, 3, this.c.p());
        y3f.c(parcel, 4, this.d.p());
        y3f.s(parcel, r);
    }
}
