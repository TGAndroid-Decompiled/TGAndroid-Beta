package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s84 extends c4 {
    public static final Parcelable.Creator<s84> CREATOR = new sbg((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s84) {
            s84 s84Var = (s84) obj;
            if (tth.a(this.a, s84Var.a) && tth.a(this.b, s84Var.b)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
