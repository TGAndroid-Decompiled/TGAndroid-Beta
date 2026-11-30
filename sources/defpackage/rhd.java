package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rhd extends c4 {
    public static final Parcelable.Creator<rhd> CREATOR = new zgd((byte) 6);
    public final chd a;
    public final chd b;

    public rhd(chd chdVar, chd chdVar2) {
        this.a = chdVar;
        this.b = chdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rhd)) {
            return false;
        }
        rhd rhdVar = (rhd) obj;
        if (sd1.d(this.a, rhdVar.a) && sd1.d(this.b, rhdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
