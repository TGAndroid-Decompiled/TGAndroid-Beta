package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nzd extends c4 {
    public static final Parcelable.Creator<nzd> CREATOR = new sxd((byte) 18);
    public final String a;

    public nzd(String str) {
        zkf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nzd)) {
            return false;
        }
        return this.a.equals(((nzd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
