package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sld extends c4 {
    public static final Parcelable.Creator<sld> CREATOR = new ukd((byte) 7);
    public final String a;

    public sld(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sld)) {
            return false;
        }
        return p1f.a(this.a, ((sld) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
