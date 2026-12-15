package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l60 extends m60 {
    public static final Parcelable.Creator<l60> CREATOR = new hxe((byte) 25);
    public final p74 a;
    public final String b;
    public final int c;

    public l60(int i, int i2, String str) {
        try {
            this.a = p74.a(i);
            this.b = str;
            this.c = i2;
        } catch (o74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        if (!h6f.a(this.a, l60Var.a) || !h6f.a(this.b, l60Var.b) || !h6f.a(Integer.valueOf(this.c), Integer.valueOf(l60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        bn9 bn9Var = new bn9(getClass().getSimpleName(), (byte) 28);
        String valueOf = String.valueOf((int) this.a.a);
        bn9 bn9Var2 = new bn9((byte) 27);
        ((bn9) bn9Var.d).d = bn9Var2;
        bn9Var.d = bn9Var2;
        bn9Var2.c = valueOf;
        bn9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            bn9Var.B(str, "errorMessage");
        }
        return bn9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        byte b = this.a.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(b);
        m9f.l(parcel, 3, this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
