package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class t70 extends v70 {
    public static final Parcelable.Creator<t70> CREATOR = new ltg((byte) 18);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final String[] d;

    public t70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        g4h.h(bArr);
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(bArr2);
        kmg o2 = kmg.o(bArr2.length, bArr2);
        g4h.h(bArr3);
        kmg o3 = kmg.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        g4h.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t70.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t70) {
            t70 t70Var = (t70) obj;
            if (a3h.a(this.a, t70Var.a) && a3h.a(this.b, t70Var.b) && a3h.a(this.c, t70Var.c)) {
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
        nof nofVar = new nof(getClass().getSimpleName(), (byte) 2);
        pig pigVar = gjg.d;
        byte[] p = this.a.p();
        nofVar.b(pigVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        nofVar.b(pigVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        nofVar.b(pigVar.c(p3.length, p3), "attestationObject");
        nofVar.b(Arrays.toString(this.d), "transports");
        return nofVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a.p());
        g6h.c(parcel, 3, this.b.p());
        g6h.c(parcel, 4, this.c.p());
        g6h.m(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
