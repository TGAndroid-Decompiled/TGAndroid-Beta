package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fpf extends c4 {
    public static final Parcelable.Creator<fpf> CREATOR = new wff((byte) 19);
    public final long a;
    public final kqe b;
    public final kqe c;
    public final kqe d;

    public fpf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        n7f.h(bArr);
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(bArr2);
        kqe o2 = kqe.o(bArr2.length, bArr2);
        n7f.h(bArr3);
        kqe o3 = kqe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fpf) {
            fpf fpfVar = (fpf) obj;
            if (this.a == fpfVar.a && l6f.a(this.b, fpfVar.b) && l6f.a(this.c, fpfVar.c) && l6f.a(this.d, fpfVar.d)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q9f.c(parcel, 2, this.b.p());
        q9f.c(parcel, 3, this.c.p());
        q9f.c(parcel, 4, this.d.p());
        q9f.s(parcel, r);
    }
}
