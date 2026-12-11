package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j2c extends c4 {
    public static final Parcelable.Creator<j2c> CREATOR = new bnd((byte) 9);
    public final h2c a;
    public final String b;

    static {
        new j2c("supported", null);
        new j2c("not-supported", null);
    }

    public j2c(String str, String str2) {
        f5f.h(str);
        try {
            this.a = h2c.a(str);
            this.b = str2;
        } catch (i2c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j2c)) {
            return false;
        }
        j2c j2cVar = (j2c) obj;
        if (!eef.a(this.a, j2cVar.a) || !eef.a(this.b, j2cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a.a);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
