package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e09 extends c4 {
    public static final Parcelable.Creator<e09> CREATOR = new jcd((byte) 28);
    public final h09 a;
    public final u51 b;

    public e09(String str, int i) {
        vye.h(str);
        try {
            this.a = h09.a(str);
            try {
                this.b = u51.a(i);
            } catch (t51 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (g09 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e09) {
            e09 e09Var = (e09) obj;
            if (this.a.equals(e09Var.a) && this.b.equals(e09Var.b)) {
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
        int r = a1f.r(parcel, 20293);
        this.a.getClass();
        a1f.l(parcel, 2, "public-key");
        a1f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        a1f.s(parcel, r);
    }
}
