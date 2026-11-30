package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nb4 extends c4 {
    public static final Parcelable.Creator<nb4> CREATOR = new knf((byte) 11);
    public final String a;

    public nb4(String str) {
        vye.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nb4)) {
            return false;
        }
        return this.a.equals(((nb4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return b00.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
