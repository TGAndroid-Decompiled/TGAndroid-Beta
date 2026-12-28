package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e70 extends f70 {
    public static final Parcelable.Creator<e70> CREATOR = new sjh((byte) 25);
    public final w74 a;
    public final String b;
    public final int c;

    public e70(int i, int i2, String str) {
        try {
            this.a = w74.a(i);
            this.b = str;
            this.c = i2;
        } catch (v74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e70)) {
            return false;
        }
        e70 e70Var = (e70) obj;
        if (!tth.a(this.a, e70Var.a) || !tth.a(this.b, e70Var.b) || !tth.a(Integer.valueOf(this.c), Integer.valueOf(e70Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        String valueOf = String.valueOf((int) this.a.a);
        y7g y7gVar2 = new y7g((byte) 6);
        ((y7g) y7gVar.d).d = y7gVar2;
        y7gVar.d = y7gVar2;
        y7gVar2.b = valueOf;
        y7gVar2.c = "errorCode";
        String str = this.b;
        if (str != null) {
            y7gVar.c(str, "errorMessage");
        }
        return y7gVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        byte b = this.a.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(b);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
