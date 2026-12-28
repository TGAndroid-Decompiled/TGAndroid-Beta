package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class if4 extends c4 {
    public static final Parcelable.Creator<if4> CREATOR = new xhi((byte) 11);
    public final String a;

    public if4(String str) {
        dvh.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof if4)) {
            return false;
        }
        return this.a.equals(((if4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return h50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
