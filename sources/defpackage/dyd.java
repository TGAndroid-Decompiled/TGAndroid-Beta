package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dyd extends c4 {
    public static final Parcelable.Creator<dyd> CREATOR = new klf((byte) 9);
    public final byd a;
    public final String b;

    static {
        new dyd("supported", null);
        new dyd("not-supported", null);
    }

    public dyd(String str, String str2) {
        g4h.h(str);
        try {
            this.a = byd.a(str);
            this.b = str2;
        } catch (cyd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dyd)) {
            return false;
        }
        dyd dydVar = (dyd) obj;
        if (!ddh.a(this.a, dydVar.a) || !ddh.a(this.b, dydVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a.a);
        g6h.l(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
