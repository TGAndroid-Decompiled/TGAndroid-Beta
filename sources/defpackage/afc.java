package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class afc extends c4 {
    public static final Parcelable.Creator<afc> CREATOR = new d2e((byte) 9);
    public final yec a;
    public final String b;

    static {
        new afc("supported", null);
        new afc("not-supported", null);
    }

    public afc(String str, String str2) {
        zkf.h(str);
        try {
            this.a = yec.a(str);
            this.b = str2;
        } catch (zec e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof afc)) {
            return false;
        }
        afc afcVar = (afc) obj;
        if (!stf.a(this.a, afcVar.a) || !stf.a(this.b, afcVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a.a);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
