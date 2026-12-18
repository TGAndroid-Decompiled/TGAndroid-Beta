package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mzf extends c4 {
    public static final Parcelable.Creator<mzf> CREATOR = new cqf((byte) 19);
    public final long a;
    public final q0f b;
    public final q0f c;
    public final q0f d;

    public mzf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        mif.h(bArr);
        q0f o = q0f.o(bArr.length, bArr);
        mif.h(bArr2);
        q0f o2 = q0f.o(bArr2.length, bArr2);
        mif.h(bArr3);
        q0f o3 = q0f.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mzf) {
            mzf mzfVar = (mzf) obj;
            if (this.a == mzfVar.a && ghf.a(this.b, mzfVar.b) && ghf.a(this.c, mzfVar.c) && ghf.a(this.d, mzfVar.d)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        hkf.c(parcel, 2, this.b.p());
        hkf.c(parcel, 3, this.c.p());
        hkf.c(parcel, 4, this.d.p());
        hkf.s(parcel, r);
    }
}
