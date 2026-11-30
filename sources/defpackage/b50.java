package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b50 extends d50 {
    public static final Parcelable.Creator<b50> CREATOR = new xqe((byte) 18);
    public final wje a;
    public final wje b;
    public final wje c;
    public final String[] d;

    public b50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        r0f.h(bArr);
        wje o = wje.o(bArr.length, bArr);
        r0f.h(bArr2);
        wje o2 = wje.o(bArr2.length, bArr2);
        r0f.h(bArr3);
        wje o3 = wje.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        r0f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b50) {
            b50 b50Var = (b50) obj;
            if (nze.a(this.a, b50Var.a) && nze.a(this.b, b50Var.b) && nze.a(this.c, b50Var.c)) {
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
        er9 er9Var = new er9(getClass().getSimpleName(), (byte) 26);
        age ageVar = sge.d;
        byte[] p = this.a.p();
        er9Var.B(ageVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        er9Var.B(ageVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        er9Var.B(ageVar.c(p3.length, p3), "attestationObject");
        er9Var.B(Arrays.toString(this.d), "transports");
        return er9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a.p());
        u2f.c(parcel, 3, this.b.p());
        u2f.c(parcel, 4, this.c.p());
        u2f.m(parcel, 5, this.d);
        u2f.s(parcel, r);
    }
}
