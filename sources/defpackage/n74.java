package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n74 extends c4 {
    public static final Parcelable.Creator<n74> CREATOR = new ukd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n74) {
            n74 n74Var = (n74) obj;
            if (p1f.a(this.a, n74Var.a) && p1f.a(this.b, n74Var.b)) {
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
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.s(parcel, r);
    }
}
