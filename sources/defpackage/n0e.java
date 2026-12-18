package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n0e extends c4 {
    public static final Parcelable.Creator<n0e> CREATOR = new pzd((byte) 7);
    public final String a;

    public n0e(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n0e)) {
            return false;
        }
        return ghf.a(this.a, ((n0e) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
