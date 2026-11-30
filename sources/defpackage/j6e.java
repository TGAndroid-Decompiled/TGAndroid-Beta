package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j6e extends c4 {
    public static final Parcelable.Creator<j6e> CREATOR = new d6e((byte) 12);
    public final die a;
    public final die b;

    public j6e(die dieVar, die dieVar2) {
        this.a = dieVar;
        this.b = dieVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j6e) {
            j6e j6eVar = (j6e) obj;
            if (txe.a(this.a, j6eVar.a) && txe.a(this.b, j6eVar.b)) {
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
        int r = a1f.r(parcel, 20293);
        byte[] bArr = null;
        die dieVar = this.a;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        a1f.c(parcel, 1, p);
        die dieVar2 = this.b;
        if (dieVar2 != null) {
            bArr = dieVar2.p();
        }
        a1f.c(parcel, 2, bArr);
        a1f.s(parcel, r);
    }
}
