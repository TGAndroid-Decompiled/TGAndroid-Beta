package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c50 extends d50 {
    public static final Parcelable.Creator<c50> CREATOR = new fpe((byte) 25);
    public final z44 a;
    public final String b;
    public final int c;

    public c50(int i, int i2, String str) {
        try {
            this.a = z44.a(i);
            this.b = str;
            this.c = i2;
        } catch (y44 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c50)) {
            return false;
        }
        c50 c50Var = (c50) obj;
        if (!txe.a(this.a, c50Var.a) || !txe.a(this.b, c50Var.b) || !txe.a(Integer.valueOf(this.c), Integer.valueOf(c50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(getClass().getSimpleName(), (byte) 25);
        String valueOf = String.valueOf((int) this.a.a);
        uq9 uq9Var2 = new uq9((byte) 24, false);
        ((uq9) uq9Var.d).d = uq9Var2;
        uq9Var.d = uq9Var2;
        uq9Var2.c = valueOf;
        uq9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            uq9Var.B(str, "errorMessage");
        }
        return uq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        byte b = this.a.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(b);
        a1f.l(parcel, 3, this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
