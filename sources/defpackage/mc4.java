package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mc4 extends c4 {
    public static final Parcelable.Creator<mc4> CREATOR = new u0e((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mc4) {
            mc4 mc4Var = (mc4) obj;
            if (lif.a(this.a, mc4Var.a) && lif.a(this.b, mc4Var.b)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.s(parcel, r);
    }
}
