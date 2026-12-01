package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mkd extends c4 {
    public static final Parcelable.Creator<mkd> CREATOR = new ujd((byte) 6);
    public final xjd a;
    public final xjd b;

    public mkd(xjd xjdVar, xjd xjdVar2) {
        this.a = xjdVar;
        this.b = xjdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkd)) {
            return false;
        }
        mkd mkdVar = (mkd) obj;
        if (ee1.d(this.a, mkdVar.a) && ee1.d(this.b, mkdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
