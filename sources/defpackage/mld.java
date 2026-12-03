package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mld extends c4 {
    public static final Parcelable.Creator<mld> CREATOR = new ukd((byte) 6);
    public final xkd a;
    public final xkd b;

    public mld(xkd xkdVar, xkd xkdVar2) {
        this.a = xkdVar;
        this.b = xkdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mld)) {
            return false;
        }
        mld mldVar = (mld) obj;
        if (qe1.d(this.a, mldVar.a) && qe1.d(this.b, mldVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
