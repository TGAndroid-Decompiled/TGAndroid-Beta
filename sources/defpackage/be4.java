package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class be4 extends c4 {
    public static final Parcelable.Creator<be4> CREATOR = new stf((byte) 11);
    public final String a;

    public be4(String str) {
        o5f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof be4)) {
            return false;
        }
        return this.a.equals(((be4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return k10.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
