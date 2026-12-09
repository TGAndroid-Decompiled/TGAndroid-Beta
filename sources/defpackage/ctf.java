package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ctf extends c4 {
    public static final Parcelable.Creator<ctf> CREATOR = new stf((byte) 4);

    public final boolean equals(Object obj) {
        if (!(obj instanceof ctf)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(0);
        r7f.s(parcel, r);
    }
}
