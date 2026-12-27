package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class imf extends c4 {
    public static final Parcelable.Creator<imf> CREATOR = new klf((byte) 7);
    public final String a;

    public imf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof imf)) {
            return false;
        }
        return a3h.a(this.a, ((imf) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
