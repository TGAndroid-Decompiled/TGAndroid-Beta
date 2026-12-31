package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vig extends e4 {
    public static final Parcelable.Creator<vig> CREATOR = new bng((byte) 16);
    public final String a;

    public vig(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vig)) {
            return false;
        }
        return se1.d(this.a, ((vig) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
