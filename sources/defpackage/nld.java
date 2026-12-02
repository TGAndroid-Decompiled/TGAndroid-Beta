package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nld extends c4 {
    public static final Parcelable.Creator<nld> CREATOR = new vkd((byte) 6);
    public final ykd a;
    public final ykd b;

    public nld(ykd ykdVar, ykd ykdVar2) {
        this.a = ykdVar;
        this.b = ykdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nld)) {
            return false;
        }
        nld nldVar = (nld) obj;
        if (qe1.d(this.a, nldVar.a) && qe1.d(this.b, nldVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
