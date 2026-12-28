package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hhi extends c4 {
    public static final Parcelable.Creator<hhi> CREATOR = new xhi((byte) 4);

    public final boolean equals(Object obj) {
        if (!(obj instanceof hhi)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.FALSE});
    }

    public final String toString() {
        return "DevicePublicKeyExtension{devicePublicKey=false}";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(0);
        wwh.s(parcel, r);
    }
}
