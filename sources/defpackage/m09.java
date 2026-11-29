package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m09 extends c4 {
    public static final Parcelable.Creator<m09> CREATOR = new vcd((byte) 28);
    public final p09 a;
    public final t61 b;

    public m09(String str, int i) {
        hze.h(str);
        try {
            this.a = p09.a(str);
            try {
                this.b = t61.a(i);
            } catch (s61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (o09 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m09) {
            m09 m09Var = (m09) obj;
            if (this.a.equals(m09Var.a) && this.b.equals(m09Var.b)) {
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
        return b10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        this.a.getClass();
        m1f.l(parcel, 2, "public-key");
        m1f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        m1f.s(parcel, r);
    }
}
