package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e60 extends g60 {
    public static final Parcelable.Creator<e60> CREATOR = new tue((byte) 18);
    public final sne a;
    public final sne b;
    public final sne c;
    public final String[] d;

    public e60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        r4f.h(bArr);
        sne o = sne.o(bArr.length, bArr);
        r4f.h(bArr2);
        sne o2 = sne.o(bArr2.length, bArr2);
        r4f.h(bArr3);
        sne o3 = sne.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        r4f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e60) {
            e60 e60Var = (e60) obj;
            if (o3f.a(this.a, e60Var.a) && o3f.a(this.b, e60Var.b) && o3f.a(this.c, e60Var.c)) {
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
        ou9 ou9Var = new ou9(getClass().getSimpleName(), (byte) 26);
        xje xjeVar = oke.d;
        byte[] p = this.a.p();
        ou9Var.B(xjeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ou9Var.B(xjeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ou9Var.B(xjeVar.c(p3.length, p3), "attestationObject");
        ou9Var.B(Arrays.toString(this.d), "transports");
        return ou9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a.p());
        u6f.c(parcel, 3, this.b.p());
        u6f.c(parcel, 4, this.c.p());
        u6f.m(parcel, 5, this.d);
        u6f.s(parcel, r);
    }
}
