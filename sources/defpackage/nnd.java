package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nnd extends c4 {
    public static final Parcelable.Creator<nnd> CREATOR = new pmd((byte) 7);
    public final String a;

    public nnd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nnd)) {
            return false;
        }
        return o3f.a(this.a, ((nnd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
