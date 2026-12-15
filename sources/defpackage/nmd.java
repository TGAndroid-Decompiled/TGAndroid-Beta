package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nmd extends c4 {
    public static final Parcelable.Creator<nmd> CREATOR = new okd((byte) 18);
    public final String a;

    public nmd(String str) {
        l7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nmd)) {
            return false;
        }
        return this.a.equals(((nmd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
