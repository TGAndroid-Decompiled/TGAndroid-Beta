package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l50 extends n50 {
    public static final Parcelable.Creator<l50> CREATOR = new zre((byte) 18);
    public final yke a;
    public final yke b;
    public final yke c;
    public final String[] d;

    public l50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        w1f.h(bArr);
        yke o = yke.o(bArr.length, bArr);
        w1f.h(bArr2);
        yke o2 = yke.o(bArr2.length, bArr2);
        w1f.h(bArr3);
        yke o3 = yke.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        w1f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l50) {
            l50 l50Var = (l50) obj;
            if (r0f.a(this.a, l50Var.a) && r0f.a(this.b, l50Var.b) && r0f.a(this.c, l50Var.c)) {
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
        gs9 gs9Var = new gs9(getClass().getSimpleName(), (byte) 26);
        dhe dheVar = uhe.d;
        byte[] p = this.a.p();
        gs9Var.B(dheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        gs9Var.B(dheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        gs9Var.B(dheVar.c(p3.length, p3), "attestationObject");
        gs9Var.B(Arrays.toString(this.d), "transports");
        return gs9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a.p());
        x3f.c(parcel, 3, this.b.p());
        x3f.c(parcel, 4, this.c.p());
        x3f.m(parcel, 5, this.d);
        x3f.s(parcel, r);
    }
}
