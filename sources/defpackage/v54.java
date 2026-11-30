package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v54 extends c4 {
    public static final Parcelable.Creator<v54> CREATOR = new zgd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v54) {
            v54 v54Var = (v54) obj;
            if (txe.a(this.a, v54Var.a) && txe.a(this.b, v54Var.b)) {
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
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.s(parcel, r);
    }
}
