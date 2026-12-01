package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r29 extends c4 {
    public static final Parcelable.Creator<r29> CREATOR = new ffd((byte) 28);
    public final u29 a;
    public final f61 b;

    public r29(String str, int i) {
        x1f.h(str);
        try {
            this.a = u29.a(str);
            try {
                this.b = f61.a(i);
            } catch (e61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (t29 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r29) {
            r29 r29Var = (r29) obj;
            if (this.a.equals(r29Var.a) && this.b.equals(r29Var.b)) {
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
        int r = y3f.r(parcel, 20293);
        this.a.getClass();
        y3f.l(parcel, 2, "public-key");
        y3f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        y3f.s(parcel, r);
    }
}
