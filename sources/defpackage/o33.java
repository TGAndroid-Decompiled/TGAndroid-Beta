package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o33 extends e4 {
    public static final Parcelable.Creator<o33> CREATOR = new bng((byte) 0);
    public final String a;
    public final String b;

    public o33(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o33)) {
            return false;
        }
        o33 o33Var = (o33) obj;
        if (t5i.a(this.a, o33Var.a) && t5i.a(this.b, o33Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
