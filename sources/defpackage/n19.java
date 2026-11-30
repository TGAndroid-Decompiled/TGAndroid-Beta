package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n19 extends c4 {
    public static final Parcelable.Creator<n19> CREATOR = new bed((byte) 28);
    public final q19 a;
    public final u51 b;

    public n19(String str, int i) {
        r0f.h(str);
        try {
            this.a = q19.a(str);
            try {
                this.b = u51.a(i);
            } catch (t51 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (p19 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n19) {
            n19 n19Var = (n19) obj;
            if (this.a.equals(n19Var.a) && this.b.equals(n19Var.b)) {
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
        return b00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        this.a.getClass();
        u2f.l(parcel, 2, "public-key");
        u2f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        u2f.s(parcel, r);
    }
}
