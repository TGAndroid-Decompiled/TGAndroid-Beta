package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ind extends c4 {
    public static final Parcelable.Creator<ind> CREATOR = new kmd((byte) 7);
    public final String a;

    public ind(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ind)) {
            return false;
        }
        return k3f.a(this.a, ((ind) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
