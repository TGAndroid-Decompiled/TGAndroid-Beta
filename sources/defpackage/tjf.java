package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tjf extends c4 {
    public static final Parcelable.Creator<tjf> CREATOR = new kaf((byte) 19);
    public final long a;
    public final yke b;
    public final yke c;
    public final yke d;

    public tjf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        w1f.h(bArr);
        yke o = yke.o(bArr.length, bArr);
        w1f.h(bArr2);
        yke o2 = yke.o(bArr2.length, bArr2);
        w1f.h(bArr3);
        yke o3 = yke.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tjf) {
            tjf tjfVar = (tjf) obj;
            if (this.a == tjfVar.a && r0f.a(this.b, tjfVar.b) && r0f.a(this.c, tjfVar.c) && r0f.a(this.d, tjfVar.d)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        x3f.c(parcel, 2, this.b.p());
        x3f.c(parcel, 3, this.c.p());
        x3f.c(parcel, 4, this.d.p());
        x3f.s(parcel, r);
    }
}
