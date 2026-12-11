package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m53 extends c4 {
    public static final Parcelable.Creator<m53> CREATOR = new bnd((byte) 0);
    public final String a;
    public final String b;

    public m53(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m53)) {
            return false;
        }
        m53 m53Var = (m53) obj;
        if (d4f.a(this.a, m53Var.a) && d4f.a(this.b, m53Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
