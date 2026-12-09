package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sce extends c4 {
    public static final Parcelable.Creator<sce> CREATOR = new mce((byte) 12);
    public final loe a;
    public final loe b;

    public sce(loe loeVar, loe loeVar2) {
        this.a = loeVar;
        this.b = loeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sce) {
            sce sceVar = (sce) obj;
            if (m4f.a(this.a, sceVar.a) && m4f.a(this.b, sceVar.b)) {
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
        int r = r7f.r(parcel, 20293);
        byte[] bArr = null;
        loe loeVar = this.a;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        r7f.c(parcel, 1, p);
        loe loeVar2 = this.b;
        if (loeVar2 != null) {
            bArr = loeVar2.p();
        }
        r7f.c(parcel, 2, bArr);
        r7f.s(parcel, r);
    }
}
