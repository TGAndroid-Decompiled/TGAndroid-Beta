package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bzb extends c4 {
    public static final Parcelable.Creator<bzb> CREATOR = new rjd((byte) 9);
    public final zyb a;
    public final String b;

    static {
        new bzb("supported", null);
        new bzb("not-supported", null);
    }

    public bzb(String str, String str2) {
        t1f.h(str);
        try {
            this.a = zyb.a(str);
            this.b = str2;
        } catch (azb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bzb)) {
            return false;
        }
        bzb bzbVar = (bzb) obj;
        if (!raf.a(this.a, bzbVar.a) || !raf.a(this.b, bzbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a.a);
        u3f.l(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
