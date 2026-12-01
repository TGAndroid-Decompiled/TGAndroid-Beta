package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ezb extends c4 {
    public static final Parcelable.Creator<ezb> CREATOR = new ujd((byte) 9);
    public final czb a;
    public final String b;

    static {
        new ezb("supported", null);
        new ezb("not-supported", null);
    }

    public ezb(String str, String str2) {
        w1f.h(str);
        try {
            this.a = czb.a(str);
            this.b = str2;
        } catch (dzb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ezb)) {
            return false;
        }
        ezb ezbVar = (ezb) obj;
        if (!uaf.a(this.a, ezbVar.a) || !uaf.a(this.b, ezbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a.a);
        x3f.l(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
