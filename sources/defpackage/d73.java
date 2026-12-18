package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d73 extends c4 {
    public static final Parcelable.Creator<d73> CREATOR = new pzd((byte) 0);
    public final String a;
    public final String b;

    public d73(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d73)) {
            return false;
        }
        d73 d73Var = (d73) obj;
        if (ghf.a(this.a, d73Var.a) && ghf.a(this.b, d73Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
