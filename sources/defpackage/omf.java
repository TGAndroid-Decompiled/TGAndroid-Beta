package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class omf extends c4 {
    public static final Parcelable.Creator<omf> CREATOR = new fdf((byte) 19);
    public final long a;
    public final sne b;
    public final sne c;
    public final sne d;

    public omf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        r4f.h(bArr);
        sne o = sne.o(bArr.length, bArr);
        r4f.h(bArr2);
        sne o2 = sne.o(bArr2.length, bArr2);
        r4f.h(bArr3);
        sne o3 = sne.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof omf) {
            omf omfVar = (omf) obj;
            if (this.a == omfVar.a && o3f.a(this.b, omfVar.b) && o3f.a(this.c, omfVar.c) && o3f.a(this.d, omfVar.d)) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u6f.c(parcel, 2, this.b.p());
        u6f.c(parcel, 3, this.c.p());
        u6f.c(parcel, 4, this.d.p());
        u6f.s(parcel, r);
    }
}
