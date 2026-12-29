package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fse extends c4 {
    public static final Parcelable.Creator<fse> CREATOR = new mfg((byte) 9);
    public final dse a;
    public final String b;

    static {
        new fse("supported", null);
        new fse("not-supported", null);
    }

    public fse(String str, String str2) {
        ryh.h(str);
        try {
            this.a = dse.a(str);
            this.b = str2;
        } catch (ese e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fse)) {
            return false;
        }
        fse fseVar = (fse) obj;
        if (!n7i.a(this.a, fseVar.a) || !n7i.a(this.b, fseVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a.a);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
