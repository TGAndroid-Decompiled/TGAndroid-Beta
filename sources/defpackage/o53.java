package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o53 extends c4 {
    public static final Parcelable.Creator<o53> CREATOR = new ind((byte) 0);
    public final String a;
    public final String b;

    public o53(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o53)) {
            return false;
        }
        o53 o53Var = (o53) obj;
        if (m4f.a(this.a, o53Var.a) && m4f.a(this.b, o53Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
