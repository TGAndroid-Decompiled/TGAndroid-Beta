package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends l60 {
    public static final Parcelable.Creator<k60> CREATOR = new eve((byte) 25);
    public final z64 a;
    public final String b;
    public final int c;

    public k60(int i, int i2, String str) {
        try {
            this.a = z64.a(i);
            this.b = str;
            this.c = i2;
        } catch (y64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) obj;
        if (!d4f.a(this.a, k60Var.a) || !d4f.a(this.b, k60Var.b) || !d4f.a(Integer.valueOf(this.c), Integer.valueOf(k60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        op9 op9Var = new op9(getClass().getSimpleName(), (byte) 27);
        String valueOf = String.valueOf((int) this.a.a);
        op9 op9Var2 = new op9((byte) 26, false);
        ((op9) op9Var.d).d = op9Var2;
        op9Var.d = op9Var2;
        op9Var2.c = valueOf;
        op9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            op9Var.B(str, "errorMessage");
        }
        return op9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        byte b = this.a.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(b);
        i7f.l(parcel, 3, this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
