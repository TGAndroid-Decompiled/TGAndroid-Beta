package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n29 extends c4 {
    public static final Parcelable.Creator<n29> CREATOR = new bfd((byte) 28);
    public final q29 a;
    public final f61 b;

    public n29(String str, int i) {
        t1f.h(str);
        try {
            this.a = q29.a(str);
            try {
                this.b = f61.a(i);
            } catch (e61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (p29 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n29) {
            n29 n29Var = (n29) obj;
            if (this.a.equals(n29Var.a) && this.b.equals(n29Var.b)) {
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
        return m00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        this.a.getClass();
        u3f.l(parcel, 2, "public-key");
        u3f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        u3f.s(parcel, r);
    }
}
