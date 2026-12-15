package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class re4 extends c4 {
    public static final Parcelable.Creator<re4> CREATOR = new pvf((byte) 11);
    public final String a;

    public re4(String str) {
        l7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof re4)) {
            return false;
        }
        return this.a.equals(((re4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
