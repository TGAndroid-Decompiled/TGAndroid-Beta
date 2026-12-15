package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new lxe((byte) 18);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        n7f.h(bArr);
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(bArr2);
        kqe o2 = kqe.o(bArr2.length, bArr2);
        n7f.h(bArr3);
        kqe o3 = kqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        n7f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (l6f.a(this.a, k60Var.a) && l6f.a(this.b, k60Var.b) && l6f.a(this.c, k60Var.c)) {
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
        en9 en9Var = new en9(getClass().getSimpleName(), (byte) 28);
        pme pmeVar = gne.d;
        byte[] p = this.a.p();
        en9Var.B(pmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        en9Var.B(pmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        en9Var.B(pmeVar.c(p3.length, p3), "attestationObject");
        en9Var.B(Arrays.toString(this.d), "transports");
        return en9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a.p());
        q9f.c(parcel, 3, this.b.p());
        q9f.c(parcel, 4, this.c.p());
        q9f.m(parcel, 5, this.d);
        q9f.s(parcel, r);
    }
}
