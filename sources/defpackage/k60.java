package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new xwe((byte) 18);
    public final wpe a;
    public final wpe b;
    public final wpe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        z6f.h(bArr);
        wpe o = wpe.o(bArr.length, bArr);
        z6f.h(bArr2);
        wpe o2 = wpe.o(bArr2.length, bArr2);
        z6f.h(bArr3);
        wpe o3 = wpe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        z6f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (x5f.a(this.a, k60Var.a) && x5f.a(this.b, k60Var.b) && x5f.a(this.c, k60Var.c)) {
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
        ym9 ym9Var = new ym9(getClass().getSimpleName(), (byte) 28);
        bme bmeVar = sme.d;
        byte[] p = this.a.p();
        ym9Var.B(bmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ym9Var.B(bmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ym9Var.B(bmeVar.c(p3.length, p3), "attestationObject");
        ym9Var.B(Arrays.toString(this.d), "transports");
        return ym9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a.p());
        c9f.c(parcel, 3, this.b.p());
        c9f.c(parcel, 4, this.c.p());
        c9f.m(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
