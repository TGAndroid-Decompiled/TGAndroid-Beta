package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aod extends c4 {
    public static final Parcelable.Creator<aod> CREATOR = new ind((byte) 6);
    public final lnd a;
    public final lnd b;

    public aod(lnd lndVar, lnd lndVar2) {
        this.a = lndVar;
        this.b = lndVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aod)) {
            return false;
        }
        aod aodVar = (aod) obj;
        if (bf1.d(this.a, aodVar.a) && bf1.d(this.b, aodVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
