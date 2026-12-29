package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d70 extends f70 {
    public static final Parcelable.Creator<d70> CREATOR = new mnh((byte) 18);
    public final lgh a;
    public final lgh b;
    public final lgh c;
    public final String[] d;

    public d70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        ryh.h(bArr);
        lgh o = lgh.o(bArr.length, bArr);
        ryh.h(bArr2);
        lgh o2 = lgh.o(bArr2.length, bArr2);
        ryh.h(bArr3);
        lgh o3 = lgh.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        ryh.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d70.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d70) {
            d70 d70Var = (d70) obj;
            if (kxh.a(this.a, d70Var.a) && kxh.a(this.b, d70Var.b) && kxh.a(this.c, d70Var.c)) {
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
        sbg sbgVar = new sbg(getClass().getSimpleName(), (byte) 7);
        rch rchVar = idh.d;
        byte[] p = this.a.p();
        sbgVar.c(rchVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        sbgVar.c(rchVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        sbgVar.c(rchVar.c(p3.length, p3), "attestationObject");
        sbgVar.c(Arrays.toString(this.d), "transports");
        return sbgVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a.p());
        n0i.c(parcel, 3, this.b.p());
        n0i.c(parcel, 4, this.c.p());
        n0i.m(parcel, 5, this.d);
        n0i.s(parcel, r);
    }
}
