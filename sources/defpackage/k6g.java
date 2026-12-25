package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k6g extends c4 {
    public static final Parcelable.Creator<k6g> CREATOR = new a7g((byte) 4);

    public final boolean equals(Object obj) {
        if (!(obj instanceof k6g)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(0);
        nlf.s(parcel, r);
    }
}
