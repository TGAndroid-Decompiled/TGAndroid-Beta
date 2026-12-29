package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e70 extends f70 {
    public static final Parcelable.Creator<e70> CREATOR = new mnh((byte) 25);
    public final x74 a;
    public final String b;
    public final int c;

    public e70(int i, int i2, String str) {
        try {
            this.a = x74.a(i);
            this.b = str;
            this.c = i2;
        } catch (w74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e70)) {
            return false;
        }
        e70 e70Var = (e70) obj;
        if (!kxh.a(this.a, e70Var.a) || !kxh.a(this.b, e70Var.b) || !kxh.a(Integer.valueOf(this.c), Integer.valueOf(e70Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        sbg sbgVar = new sbg(getClass().getSimpleName(), (byte) 7);
        String valueOf = String.valueOf((int) this.a.a);
        sbg sbgVar2 = new sbg((byte) 6);
        ((sbg) sbgVar.d).d = sbgVar2;
        sbgVar.d = sbgVar2;
        sbgVar2.b = valueOf;
        sbgVar2.c = "errorCode";
        String str = this.b;
        if (str != null) {
            sbgVar.c(str, "errorMessage");
        }
        return sbgVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        byte b = this.a.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(b);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
