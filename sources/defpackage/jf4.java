package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jf4 extends c4 {
    public static final Parcelable.Creator<jf4> CREATOR = new rli((byte) 11);
    public final String a;

    public jf4(String str) {
        ryh.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jf4)) {
            return false;
        }
        return this.a.equals(((jf4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return h50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
