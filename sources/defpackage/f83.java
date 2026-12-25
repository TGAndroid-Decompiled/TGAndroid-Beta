package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f83 extends c4 {
    public static final Parcelable.Creator<f83> CREATOR = new u0e((byte) 0);
    public final String a;
    public final String b;

    public f83(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f83)) {
            return false;
        }
        f83 f83Var = (f83) obj;
        if (lif.a(this.a, f83Var.a) && lif.a(this.b, f83Var.b)) {
            return true;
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
