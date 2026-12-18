package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v60 extends x60 {
    public static final Parcelable.Creator<v60> CREATOR = new s7f((byte) 18);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final String[] d;

    public v60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        mif.h(bArr);
        q0f o = q0f.o(bArr.length, bArr);
        mif.h(bArr2);
        q0f o2 = q0f.o(bArr2.length, bArr2);
        mif.h(bArr3);
        q0f o3 = q0f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        mif.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v60) {
            v60 v60Var = (v60) obj;
            if (ghf.a(this.a, v60Var.a) && ghf.a(this.b, v60Var.b) && ghf.a(this.c, v60Var.c)) {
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
        r2e r2eVar = new r2e(getClass().getSimpleName(), (byte) 2);
        vwe vweVar = mxe.d;
        byte[] p = this.a.p();
        r2eVar.b(vweVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        r2eVar.b(vweVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        r2eVar.b(vweVar.c(p3.length, p3), "attestationObject");
        r2eVar.b(Arrays.toString(this.d), "transports");
        return r2eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a.p());
        hkf.c(parcel, 3, this.b.p());
        hkf.c(parcel, 4, this.c.p());
        hkf.m(parcel, 5, this.d);
        hkf.s(parcel, r);
    }
}
