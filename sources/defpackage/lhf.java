package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lhf extends c4 {
    public static final Parcelable.Creator<lhf> CREATOR = new c8f((byte) 19);
    public final long a;
    public final qie b;
    public final qie c;
    public final qie d;

    public lhf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        hze.h(bArr);
        qie o = qie.o(bArr.length, bArr);
        hze.h(bArr2);
        qie o2 = qie.o(bArr2.length, bArr2);
        hze.h(bArr3);
        qie o3 = qie.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lhf) {
            lhf lhfVar = (lhf) obj;
            if (this.a == lhfVar.a && fye.a(this.b, lhfVar.b) && fye.a(this.c, lhfVar.c) && fye.a(this.d, lhfVar.d)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m1f.c(parcel, 2, this.b.p());
        m1f.c(parcel, 3, this.c.p());
        m1f.c(parcel, 4, this.d.p());
        m1f.s(parcel, r);
    }
}
