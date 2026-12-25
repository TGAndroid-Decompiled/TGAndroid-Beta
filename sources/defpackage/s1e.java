package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s1e extends c4 {
    public static final Parcelable.Creator<s1e> CREATOR = new u0e((byte) 7);
    public final String a;

    public s1e(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s1e)) {
            return false;
        }
        return lif.a(this.a, ((s1e) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
