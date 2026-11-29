package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c60 extends d60 {
    public static final Parcelable.Creator<c60> CREATOR = new rpe((byte) 25);
    public final v54 a;
    public final String b;
    public final int c;

    public c60(int i, int i2, String str) {
        try {
            this.a = v54.a(i);
            this.b = str;
            this.c = i2;
        } catch (u54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        if (!fye.a(this.a, c60Var.a) || !fye.a(this.b, c60Var.b) || !fye.a(Integer.valueOf(this.c), Integer.valueOf(c60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        gq9 gq9Var = new gq9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        gq9 gq9Var2 = new gq9((byte) 25, false);
        ((gq9) gq9Var.d).d = gq9Var2;
        gq9Var.d = gq9Var2;
        gq9Var2.c = valueOf;
        gq9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            gq9Var.B(str, "errorMessage");
        }
        return gq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        byte b = this.a.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(b);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
