package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l84 extends c4 {
    public static final Parcelable.Creator<l84> CREATOR = new fpd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l84) {
            l84 l84Var = (l84) obj;
            if (j6f.a(this.a, l84Var.a) && j6f.a(this.b, l84Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.s(parcel, r);
    }
}
