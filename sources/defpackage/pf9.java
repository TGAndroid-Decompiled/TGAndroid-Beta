package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pf9 extends c4 {
    public static final Parcelable.Creator<pf9> CREATOR = new sxd((byte) 28);
    public final sf9 a;
    public final w81 b;

    public pf9(String str, int i) {
        zkf.h(str);
        try {
            this.a = sf9.a(str);
            try {
                this.b = w81.a(i);
            } catch (v81 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (rf9 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pf9) {
            pf9 pf9Var = (pf9) obj;
            if (this.a.equals(pf9Var.a) && this.b.equals(pf9Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return y50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        this.a.getClass();
        umf.l(parcel, 2, "public-key");
        umf.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        umf.s(parcel, r);
    }
}
