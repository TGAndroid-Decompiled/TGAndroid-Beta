package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jd4 extends c4 {
    public static final Parcelable.Creator<jd4> CREATOR = new erf((byte) 11);
    public final String a;

    public jd4(String str) {
        u2f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jd4)) {
            return false;
        }
        return this.a.equals(((jd4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return z00.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
