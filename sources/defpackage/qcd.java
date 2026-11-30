package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qcd extends c4 {
    public static final Parcelable.Creator<qcd> CREATOR = new zgd((byte) 16);
    public final String a;

    public qcd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qcd)) {
            return false;
        }
        return sd1.d(this.a, ((qcd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
