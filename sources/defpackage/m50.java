package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m50 extends n50 {
    public static final Parcelable.Creator<m50> CREATOR = new zre((byte) 25);
    public final y54 a;
    public final String b;
    public final int c;

    public m50(int i, int i2, String str) {
        try {
            this.a = y54.a(i);
            this.b = str;
            this.c = i2;
        } catch (x54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m50)) {
            return false;
        }
        m50 m50Var = (m50) obj;
        if (!r0f.a(this.a, m50Var.a) || !r0f.a(this.b, m50Var.b) || !r0f.a(Integer.valueOf(this.c), Integer.valueOf(m50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        gs9 gs9Var = new gs9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        gs9 gs9Var2 = new gs9((byte) 25, false);
        ((gs9) gs9Var.d).d = gs9Var2;
        gs9Var.d = gs9Var2;
        gs9Var2.c = valueOf;
        gs9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            gs9Var.B(str, "errorMessage");
        }
        return gs9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        byte b = this.a.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(b);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
