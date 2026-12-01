package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l43 extends c4 {
    public static final Parcelable.Creator<l43> CREATOR = new vjd((byte) 0);
    public final String a;
    public final String b;

    public l43(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l43)) {
            return false;
        }
        l43 l43Var = (l43) obj;
        if (s0f.a(this.a, l43Var.a) && s0f.a(this.b, l43Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
