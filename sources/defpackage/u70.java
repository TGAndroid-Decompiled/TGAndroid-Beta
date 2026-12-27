package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u70 extends v70 {
    public static final Parcelable.Creator<u70> CREATOR = new ltg((byte) 25);
    public final mb4 a;
    public final String b;
    public final int c;

    public u70(int i, int i2, String str) {
        try {
            this.a = mb4.a(i);
            this.b = str;
            this.c = i2;
        } catch (lb4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        if (!a3h.a(this.a, u70Var.a) || !a3h.a(this.b, u70Var.b) || !a3h.a(Integer.valueOf(this.c), Integer.valueOf(u70Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        nof nofVar = new nof(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        nof nofVar2 = new nof((byte) 1);
        ((nof) nofVar.d).d = nofVar2;
        nofVar.d = nofVar2;
        nofVar2.c = valueOf;
        nofVar2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            nofVar.b(str, "errorMessage");
        }
        return nofVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        byte b = this.a.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(b);
        g6h.l(parcel, 3, this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
