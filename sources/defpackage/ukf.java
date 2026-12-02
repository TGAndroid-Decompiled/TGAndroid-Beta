package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ukf extends c4 {
    public static final Parcelable.Creator<ukf> CREATOR = new lbf((byte) 19);
    public final long a;
    public final yle b;
    public final yle c;
    public final yle d;

    public ukf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        v2f.h(bArr);
        yle o = yle.o(bArr.length, bArr);
        v2f.h(bArr2);
        yle o2 = yle.o(bArr2.length, bArr2);
        v2f.h(bArr3);
        yle o3 = yle.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ukf) {
            ukf ukfVar = (ukf) obj;
            if (this.a == ukfVar.a && q1f.a(this.b, ukfVar.b) && q1f.a(this.c, ukfVar.c) && q1f.a(this.d, ukfVar.d)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        w4f.c(parcel, 2, this.b.p());
        w4f.c(parcel, 3, this.c.p());
        w4f.c(parcel, 4, this.d.p());
        w4f.s(parcel, r);
    }
}
