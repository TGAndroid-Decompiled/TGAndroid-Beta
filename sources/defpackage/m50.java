package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m50 extends n50 {
    public static final Parcelable.Creator<m50> CREATOR = new wre((byte) 25);
    public final x54 a;
    public final String b;
    public final int c;

    public m50(int i, int i2, String str) {
        try {
            this.a = x54.a(i);
            this.b = str;
            this.c = i2;
        } catch (w54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m50)) {
            return false;
        }
        m50 m50Var = (m50) obj;
        if (!o0f.a(this.a, m50Var.a) || !o0f.a(this.b, m50Var.b) || !o0f.a(Integer.valueOf(this.c), Integer.valueOf(m50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ds9 ds9Var = new ds9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        ds9 ds9Var2 = new ds9((byte) 25, false);
        ((ds9) ds9Var.d).d = ds9Var2;
        ds9Var.d = ds9Var2;
        ds9Var2.c = valueOf;
        ds9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ds9Var.B(str, "errorMessage");
        }
        return ds9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        byte b = this.a.a;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(b);
        u3f.l(parcel, 3, this.b);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
