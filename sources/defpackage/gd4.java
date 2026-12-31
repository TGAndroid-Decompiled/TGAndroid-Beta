package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gd4 extends e4 {
    public static final Parcelable.Creator<gd4> CREATOR = new cti((byte) 11);
    public final String a;

    public gd4(String str) {
        z6i.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gd4)) {
            return false;
        }
        return this.a.equals(((gd4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return c50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
