package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b60 extends d60 {
    public static final Parcelable.Creator<b60> CREATOR = new rpe((byte) 18);
    public final qie a;
    public final qie b;
    public final qie c;
    public final String[] d;

    public b60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        hze.h(bArr);
        qie o = qie.o(bArr.length, bArr);
        hze.h(bArr2);
        qie o2 = qie.o(bArr2.length, bArr2);
        hze.h(bArr3);
        qie o3 = qie.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        hze.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b60) {
            b60 b60Var = (b60) obj;
            if (fye.a(this.a, b60Var.a) && fye.a(this.b, b60Var.b) && fye.a(this.c, b60Var.c)) {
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
        gq9 gq9Var = new gq9(getClass().getSimpleName(), (byte) 26);
        uee ueeVar = mfe.d;
        byte[] p = this.a.p();
        gq9Var.B(ueeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        gq9Var.B(ueeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        gq9Var.B(ueeVar.c(p3.length, p3), "attestationObject");
        gq9Var.B(Arrays.toString(this.d), "transports");
        return gq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a.p());
        m1f.c(parcel, 3, this.b.p());
        m1f.c(parcel, 4, this.c.p());
        m1f.m(parcel, 5, this.d);
        m1f.s(parcel, r);
    }
}
