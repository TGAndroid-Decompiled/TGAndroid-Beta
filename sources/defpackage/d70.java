package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d70 extends f70 {
    public static final Parcelable.Creator<d70> CREATOR = new sjh((byte) 18);
    public final rch a;
    public final rch b;
    public final rch c;
    public final String[] d;

    public d70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        dvh.h(bArr);
        rch o = rch.o(bArr.length, bArr);
        dvh.h(bArr2);
        rch o2 = rch.o(bArr2.length, bArr2);
        dvh.h(bArr3);
        rch o3 = rch.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        dvh.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d70.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d70) {
            d70 d70Var = (d70) obj;
            if (tth.a(this.a, d70Var.a) && tth.a(this.b, d70Var.b) && tth.a(this.c, d70Var.c)) {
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
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        x8h x8hVar = o9h.d;
        byte[] p = this.a.p();
        y7gVar.c(x8hVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        y7gVar.c(x8hVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        y7gVar.c(x8hVar.c(p3.length, p3), "attestationObject");
        y7gVar.c(Arrays.toString(this.d), "transports");
        return y7gVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a.p());
        wwh.c(parcel, 3, this.b.p());
        wwh.c(parcel, 4, this.c.p());
        wwh.m(parcel, 5, this.d);
        wwh.s(parcel, r);
    }
}
