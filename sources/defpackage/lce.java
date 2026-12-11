package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lce extends c4 {
    public static final Parcelable.Creator<lce> CREATOR = new fce((byte) 12);
    public final doe a;
    public final doe b;

    public lce(doe doeVar, doe doeVar2) {
        this.a = doeVar;
        this.b = doeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lce) {
            lce lceVar = (lce) obj;
            if (d4f.a(this.a, lceVar.a) && d4f.a(this.b, lceVar.b)) {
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
        int r = i7f.r(parcel, 20293);
        byte[] bArr = null;
        doe doeVar = this.a;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        i7f.c(parcel, 1, p);
        doe doeVar2 = this.b;
        if (doeVar2 != null) {
            bArr = doeVar2.p();
        }
        i7f.c(parcel, 2, bArr);
        i7f.s(parcel, r);
    }
}
