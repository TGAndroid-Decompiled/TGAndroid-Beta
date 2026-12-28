package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class epe extends c4 {
    public static final Parcelable.Creator<epe> CREATOR = new sbg((byte) 9);
    public final cpe a;
    public final String b;

    static {
        new epe("supported", null);
        new epe("not-supported", null);
    }

    public epe(String str, String str2) {
        dvh.h(str);
        try {
            this.a = cpe.a(str);
            this.b = str2;
        } catch (dpe e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof epe)) {
            return false;
        }
        epe epeVar = (epe) obj;
        if (!w3i.a(this.a, epeVar.a) || !w3i.a(this.b, epeVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a.a);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
