package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i39 extends c4 {
    public static final Parcelable.Creator<i39> CREATOR = new dgd((byte) 28);
    public final l39 a;
    public final s61 b;

    public i39(String str, int i) {
        u2f.h(str);
        try {
            this.a = l39.a(str);
            try {
                this.b = s61.a(i);
            } catch (r61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (k39 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i39) {
            i39 i39Var = (i39) obj;
            if (this.a.equals(i39Var.a) && this.b.equals(i39Var.b)) {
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
        return a10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        this.a.getClass();
        v4f.l(parcel, 2, "public-key");
        v4f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        v4f.s(parcel, r);
    }
}
