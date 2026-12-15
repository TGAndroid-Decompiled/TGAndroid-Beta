package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qe4 extends c4 {
    public static final Parcelable.Creator<qe4> CREATOR = new nvf((byte) 11);
    public final String a;

    public qe4(String str) {
        j7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qe4)) {
            return false;
        }
        return this.a.equals(((qe4) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
