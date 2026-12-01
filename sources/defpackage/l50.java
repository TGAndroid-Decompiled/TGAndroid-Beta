package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l50 extends n50 {
    public static final Parcelable.Creator<l50> CREATOR = new ase((byte) 18);
    public final zke a;
    public final zke b;
    public final zke c;
    public final String[] d;

    public l50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        x1f.h(bArr);
        zke o = zke.o(bArr.length, bArr);
        x1f.h(bArr2);
        zke o2 = zke.o(bArr2.length, bArr2);
        x1f.h(bArr3);
        zke o3 = zke.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        x1f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l50) {
            l50 l50Var = (l50) obj;
            if (s0f.a(this.a, l50Var.a) && s0f.a(this.b, l50Var.b) && s0f.a(this.c, l50Var.c)) {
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
        is9 is9Var = new is9(getClass().getSimpleName(), (byte) 26);
        ehe eheVar = vhe.d;
        byte[] p = this.a.p();
        is9Var.B(eheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        is9Var.B(eheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        is9Var.B(eheVar.c(p3.length, p3), "attestationObject");
        is9Var.B(Arrays.toString(this.d), "transports");
        return is9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a.p());
        y3f.c(parcel, 3, this.b.p());
        y3f.c(parcel, 4, this.c.p());
        y3f.m(parcel, 5, this.d);
        y3f.s(parcel, r);
    }
}
