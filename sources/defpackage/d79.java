package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d79 extends c4 {
    public static final Parcelable.Creator<d79> CREATOR = new okd((byte) 28);
    public final g79 a;
    public final f71 b;

    public d79(String str, int i) {
        l7f.h(str);
        try {
            this.a = g79.a(str);
            try {
                this.b = f71.a(i);
            } catch (e71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (f79 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d79) {
            d79 d79Var = (d79) obj;
            if (this.a.equals(d79Var.a) && this.b.equals(d79Var.b)) {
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
        return o40.k("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        this.a.getClass();
        o9f.l(parcel, 2, "public-key");
        o9f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        o9f.s(parcel, r);
    }
}
