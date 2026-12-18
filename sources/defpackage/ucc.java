package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ucc extends c4 {
    public static final Parcelable.Creator<ucc> CREATOR = new pzd((byte) 9);
    public final scc a;
    public final String b;

    static {
        new ucc("supported", null);
        new ucc("not-supported", null);
    }

    public ucc(String str, String str2) {
        mif.h(str);
        try {
            this.a = scc.a(str);
            this.b = str2;
        } catch (tcc e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ucc)) {
            return false;
        }
        ucc uccVar = (ucc) obj;
        if (!frf.a(this.a, uccVar.a) || !frf.a(this.b, uccVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
