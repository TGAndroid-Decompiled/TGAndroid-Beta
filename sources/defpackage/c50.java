package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c50 extends d50 {
    public static final Parcelable.Creator<c50> CREATOR = new xqe((byte) 25);
    public final c54 a;
    public final String b;
    public final int c;

    public c50(int i, int i2, String str) {
        try {
            this.a = c54.a(i);
            this.b = str;
            this.c = i2;
        } catch (b54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c50)) {
            return false;
        }
        c50 c50Var = (c50) obj;
        if (!nze.a(this.a, c50Var.a) || !nze.a(this.b, c50Var.b) || !nze.a(Integer.valueOf(this.c), Integer.valueOf(c50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        er9 er9Var = new er9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        er9 er9Var2 = new er9((byte) 25, false);
        ((er9) er9Var.d).d = er9Var2;
        er9Var.d = er9Var2;
        er9Var2.c = valueOf;
        er9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            er9Var.B(str, "errorMessage");
        }
        return er9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        byte b = this.a.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(b);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
