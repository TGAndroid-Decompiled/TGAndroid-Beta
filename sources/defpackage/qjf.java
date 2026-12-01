package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qjf extends c4 {
    public static final Parcelable.Creator<qjf> CREATOR = new haf((byte) 19);
    public final long a;
    public final vke b;
    public final vke c;
    public final vke d;

    public qjf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        t1f.h(bArr);
        vke o = vke.o(bArr.length, bArr);
        t1f.h(bArr2);
        vke o2 = vke.o(bArr2.length, bArr2);
        t1f.h(bArr3);
        vke o3 = vke.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qjf) {
            qjf qjfVar = (qjf) obj;
            if (this.a == qjfVar.a && o0f.a(this.b, qjfVar.b) && o0f.a(this.c, qjfVar.c) && o0f.a(this.d, qjfVar.d)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u3f.c(parcel, 2, this.b.p());
        u3f.c(parcel, 3, this.c.p());
        u3f.c(parcel, 4, this.d.p());
        u3f.s(parcel, r);
    }
}
