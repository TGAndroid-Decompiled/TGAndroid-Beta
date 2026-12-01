package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nkd extends c4 {
    public static final Parcelable.Creator<nkd> CREATOR = new vjd((byte) 6);
    public final yjd a;
    public final yjd b;

    public nkd(yjd yjdVar, yjd yjdVar2) {
        this.a = yjdVar;
        this.b = yjdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkd)) {
            return false;
        }
        nkd nkdVar = (nkd) obj;
        if (ee1.d(this.a, nkdVar.a) && ee1.d(this.b, nkdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
