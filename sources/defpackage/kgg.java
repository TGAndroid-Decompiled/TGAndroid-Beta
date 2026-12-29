package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kgg extends c4 {
    public static final Parcelable.Creator<kgg> CREATOR = new mfg((byte) 7);
    public final String a;

    public kgg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kgg)) {
            return false;
        }
        return kxh.a(this.a, ((kgg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
