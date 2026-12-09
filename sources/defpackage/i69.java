package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i69 extends c4 {
    public static final Parcelable.Creator<i69> CREATOR = new rid((byte) 28);
    public final l69 a;
    public final c71 b;

    public i69(String str, int i) {
        o5f.h(str);
        try {
            this.a = l69.a(str);
            try {
                this.b = c71.a(i);
            } catch (b71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (k69 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i69) {
            i69 i69Var = (i69) obj;
            if (this.a.equals(i69Var.a) && this.b.equals(i69Var.b)) {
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
        return k10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        this.a.getClass();
        r7f.l(parcel, 2, "public-key");
        r7f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        r7f.s(parcel, r);
    }
}
