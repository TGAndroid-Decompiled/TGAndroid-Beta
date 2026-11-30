package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b50 extends d50 {
    public static final Parcelable.Creator<b50> CREATOR = new fpe((byte) 18);
    public final die a;
    public final die b;
    public final die c;
    public final String[] d;

    public b50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        vye.h(bArr);
        die o = die.o(bArr.length, bArr);
        vye.h(bArr2);
        die o2 = die.o(bArr2.length, bArr2);
        vye.h(bArr3);
        die o3 = die.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        vye.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b50) {
            b50 b50Var = (b50) obj;
            if (txe.a(this.a, b50Var.a) && txe.a(this.b, b50Var.b) && txe.a(this.c, b50Var.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(getClass().getSimpleName(), (byte) 25);
        iee ieeVar = zee.d;
        byte[] p = this.a.p();
        uq9Var.B(ieeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        uq9Var.B(ieeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        uq9Var.B(ieeVar.c(p3.length, p3), "attestationObject");
        uq9Var.B(Arrays.toString(this.d), "transports");
        return uq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a.p());
        a1f.c(parcel, 3, this.b.p());
        a1f.c(parcel, 4, this.c.p());
        a1f.m(parcel, 5, this.d);
        a1f.s(parcel, r);
    }
}
