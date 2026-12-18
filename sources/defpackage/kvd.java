package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kvd extends c4 {
    public static final Parcelable.Creator<kvd> CREATOR = new pzd((byte) 16);
    public final String a;

    public kvd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kvd)) {
            return false;
        }
        return vf1.d(this.a, ((kvd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
