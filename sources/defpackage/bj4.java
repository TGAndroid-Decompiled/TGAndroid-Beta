package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bj4 extends c4 {
    public static final Parcelable.Creator<bj4> CREATOR = new qrh((byte) 11);
    public final String a;

    public bj4(String str) {
        g4h.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bj4)) {
            return false;
        }
        return this.a.equals(((bj4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return w50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
