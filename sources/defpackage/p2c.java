package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class p2c extends c4 {
    public static final Parcelable.Creator<p2c> CREATOR = new ind((byte) 9);
    public final n2c a;
    public final String b;

    static {
        new p2c("supported", null);
        new p2c("not-supported", null);
    }

    public p2c(String str, String str2) {
        o5f.h(str);
        try {
            this.a = n2c.a(str);
            this.b = str2;
        } catch (o2c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p2c)) {
            return false;
        }
        p2c p2cVar = (p2c) obj;
        if (!mef.a(this.a, p2cVar.a) || !mef.a(this.b, p2cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a.a);
        r7f.l(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
