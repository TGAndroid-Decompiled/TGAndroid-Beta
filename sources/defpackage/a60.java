package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a60 extends b60 {
    public static final Parcelable.Creator<a60> CREATOR = new yse((byte) 25);
    public final t64 a;
    public final String b;
    public final int c;

    public a60(int i, int i2, String str) {
        try {
            this.a = t64.a(i);
            this.b = str;
            this.c = i2;
        } catch (s64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        if (!p1f.a(this.a, a60Var.a) || !p1f.a(this.b, a60Var.b) || !p1f.a(Integer.valueOf(this.c), Integer.valueOf(a60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        ys9 ys9Var2 = new ys9((byte) 25, false);
        ((ys9) ys9Var.d).d = ys9Var2;
        ys9Var.d = ys9Var2;
        ys9Var2.c = valueOf;
        ys9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ys9Var.B(str, "errorMessage");
        }
        return ys9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        byte b = this.a.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(b);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
