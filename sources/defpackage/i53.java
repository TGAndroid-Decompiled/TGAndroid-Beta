package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i53 extends c4 {
    public static final Parcelable.Creator<i53> CREATOR = new pmd((byte) 0);
    public final String a;
    public final String b;

    public i53(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i53)) {
            return false;
        }
        i53 i53Var = (i53) obj;
        if (o3f.a(this.a, i53Var.a) && o3f.a(this.b, i53Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
