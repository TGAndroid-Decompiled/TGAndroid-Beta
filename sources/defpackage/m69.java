package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m69 extends c4 {
    public static final Parcelable.Creator<m69> CREATOR = new f7g((byte) 28);
    public final p69 a;
    public final m71 b;

    public m69(String str, int i) {
        dvh.h(str);
        try {
            this.a = p69.a(str);
            try {
                this.b = m71.a(i);
            } catch (l71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (o69 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m69) {
            m69 m69Var = (m69) obj;
            if (this.a.equals(m69Var.a) && this.b.equals(m69Var.b)) {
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
        return h50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        this.a.getClass();
        wwh.l(parcel, 2, "public-key");
        wwh.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        wwh.s(parcel, r);
    }
}
