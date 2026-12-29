package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u4h extends c4 {
    public static final Parcelable.Creator<u4h> CREATOR = new o4h((byte) 12);
    public final lgh a;
    public final lgh b;

    public u4h(lgh lghVar, lgh lghVar2) {
        this.a = lghVar;
        this.b = lghVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u4h) {
            u4h u4hVar = (u4h) obj;
            if (kxh.a(this.a, u4hVar.a) && kxh.a(this.b, u4hVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = n0i.r(parcel, 20293);
        byte[] bArr = null;
        lgh lghVar = this.a;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        n0i.c(parcel, 1, p);
        lgh lghVar2 = this.b;
        if (lghVar2 != null) {
            bArr = lghVar2.p();
        }
        n0i.c(parcel, 2, bArr);
        n0i.s(parcel, r);
    }
}
