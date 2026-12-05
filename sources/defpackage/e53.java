package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e53 extends c4 {
    public static final Parcelable.Creator<e53> CREATOR = new kmd((byte) 0);
    public final String a;
    public final String b;

    public e53(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e53)) {
            return false;
        }
        e53 e53Var = (e53) obj;
        if (k3f.a(this.a, e53Var.a) && k3f.a(this.b, e53Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.s(parcel, r);
    }
}
