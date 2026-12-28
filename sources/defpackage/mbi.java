package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mbi extends c4 {
    public static final Parcelable.Creator<mbi> CREATOR = new d2i((byte) 19);
    public final long a;
    public final rch b;
    public final rch c;
    public final rch d;

    public mbi(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        dvh.h(bArr);
        rch o = rch.o(bArr.length, bArr);
        dvh.h(bArr2);
        rch o2 = rch.o(bArr2.length, bArr2);
        dvh.h(bArr3);
        rch o3 = rch.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mbi) {
            mbi mbiVar = (mbi) obj;
            if (this.a == mbiVar.a && tth.a(this.b, mbiVar.b) && tth.a(this.c, mbiVar.c) && tth.a(this.d, mbiVar.d)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        wwh.c(parcel, 2, this.b.p());
        wwh.c(parcel, 3, this.c.p());
        wwh.c(parcel, 4, this.d.p());
        wwh.s(parcel, r);
    }
}
