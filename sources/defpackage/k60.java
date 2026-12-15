package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new hxe((byte) 18);
    public final gqe a;
    public final gqe b;
    public final gqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        j7f.h(bArr);
        gqe o = gqe.o(bArr.length, bArr);
        j7f.h(bArr2);
        gqe o2 = gqe.o(bArr2.length, bArr2);
        j7f.h(bArr3);
        gqe o3 = gqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        j7f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (h6f.a(this.a, k60Var.a) && h6f.a(this.b, k60Var.b) && h6f.a(this.c, k60Var.c)) {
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
        bn9 bn9Var = new bn9(getClass().getSimpleName(), (byte) 28);
        lme lmeVar = cne.d;
        byte[] p = this.a.p();
        bn9Var.B(lmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        bn9Var.B(lmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        bn9Var.B(lmeVar.c(p3.length, p3), "attestationObject");
        bn9Var.B(Arrays.toString(this.d), "transports");
        return bn9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a.p());
        m9f.c(parcel, 3, this.b.p());
        m9f.c(parcel, 4, this.c.p());
        m9f.m(parcel, 5, this.d);
        m9f.s(parcel, r);
    }
}
