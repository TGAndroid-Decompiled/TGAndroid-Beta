package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eae extends c4 {
    public static final Parcelable.Creator<eae> CREATOR = new y9e((byte) 12);
    public final xle a;
    public final xle b;

    public eae(xle xleVar, xle xleVar2) {
        this.a = xleVar;
        this.b = xleVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eae) {
            eae eaeVar = (eae) obj;
            if (p1f.a(this.a, eaeVar.a) && p1f.a(this.b, eaeVar.b)) {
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
        int r = v4f.r(parcel, 20293);
        byte[] bArr = null;
        xle xleVar = this.a;
        if (xleVar == null) {
            p = null;
        } else {
            p = xleVar.p();
        }
        v4f.c(parcel, 1, p);
        xle xleVar2 = this.b;
        if (xleVar2 != null) {
            bArr = xleVar2.p();
        }
        v4f.c(parcel, 2, bArr);
        v4f.s(parcel, r);
    }
}
