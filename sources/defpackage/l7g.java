package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l7g extends c4 {
    public static final Parcelable.Creator<l7g> CREATOR = new sbg((byte) 16);
    public final String a;

    public l7g(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l7g)) {
            return false;
        }
        return gf1.d(this.a, ((l7g) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
