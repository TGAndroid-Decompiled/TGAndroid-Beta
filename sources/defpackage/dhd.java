package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dhd extends c4 {
    public static final Parcelable.Creator<dhd> CREATOR = new efd((byte) 18);
    public final String a;

    public dhd(String str) {
        w1f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dhd)) {
            return false;
        }
        return this.a.equals(((dhd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
