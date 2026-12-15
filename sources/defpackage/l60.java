package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l60 extends m60 {
    public static final Parcelable.Creator<l60> CREATOR = new xwe((byte) 25);
    public final n74 a;
    public final String b;
    public final int c;

    public l60(int i, int i2, String str) {
        try {
            this.a = n74.a(i);
            this.b = str;
            this.c = i2;
        } catch (m74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        if (!x5f.a(this.a, l60Var.a) || !x5f.a(this.b, l60Var.b) || !x5f.a(Integer.valueOf(this.c), Integer.valueOf(l60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ym9 ym9Var = new ym9(getClass().getSimpleName(), (byte) 28);
        String valueOf = String.valueOf((int) this.a.a);
        ym9 ym9Var2 = new ym9((byte) 27);
        ((ym9) ym9Var.d).d = ym9Var2;
        ym9Var.d = ym9Var2;
        ym9Var2.c = valueOf;
        ym9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ym9Var.B(str, "errorMessage");
        }
        return ym9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        byte b = this.a.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(b);
        c9f.l(parcel, 3, this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
