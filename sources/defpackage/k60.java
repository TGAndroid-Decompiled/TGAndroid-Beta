package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new jxe((byte) 18);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        l7f.h(bArr);
        iqe o = iqe.o(bArr.length, bArr);
        l7f.h(bArr2);
        iqe o2 = iqe.o(bArr2.length, bArr2);
        l7f.h(bArr3);
        iqe o3 = iqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        l7f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (j6f.a(this.a, k60Var.a) && j6f.a(this.b, k60Var.b) && j6f.a(this.c, k60Var.c)) {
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
        cn9 cn9Var = new cn9(getClass().getSimpleName(), (byte) 28);
        nme nmeVar = ene.d;
        byte[] p = this.a.p();
        cn9Var.B(nmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        cn9Var.B(nmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        cn9Var.B(nmeVar.c(p3.length, p3), "attestationObject");
        cn9Var.B(Arrays.toString(this.d), "transports");
        return cn9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a.p());
        o9f.c(parcel, 3, this.b.p());
        o9f.c(parcel, 4, this.c.p());
        o9f.m(parcel, 5, this.d);
        o9f.s(parcel, r);
    }
}
