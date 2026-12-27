package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uif extends c4 {
    public static final Parcelable.Creator<uif> CREATOR = new zgf((byte) 18);
    public final String a;

    public uif(String str) {
        g4h.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uif)) {
            return false;
        }
        return this.a.equals(((uif) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
